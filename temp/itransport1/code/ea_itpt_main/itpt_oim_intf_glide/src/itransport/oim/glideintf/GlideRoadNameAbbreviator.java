package itransport.oim.glideintf;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Hashtable;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

/**
 *
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: GlideInterface Communication with Extrernal Application (Scats)
 * and with Internal Application (OI Engine)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * This class represents a road name abbreviator. It reads in rules from a file
 * and sets up a set of rules for abbreviation. When a road name is required to
 * be abbreviated, it applies these rules and returns the abbreviated road name.
 * Format of file which is used for abbreviating a token : <original words> ','
 * <abbreviated word> ',' { 'N' | 'E' } where 'E' refers to an expressway, 'N'
 * refers to a non-expressway. Note that <original words> consists of a few
 * words. Other Rules : 1) If a token is a number, take it completely. 2) If
 * '*', '-', '[', or '(' is encountered, discard all remaining characters in the
 * line from and including this character. 3) If the road name string contains
 * an expressway token, keep only this token.
 *
 * @author Wang Shao Jun (CET)
 * @version 1.0, 23 Jun 2003
 */

public class GlideRoadNameAbbreviator {

	private Hashtable<String, AbbreToken> AbbreToken_HTable;
	private static Logger _log = Logger.getLogger(GlideRoadNameAbbreviator.class);

	public static void main(String[] argv) {
		if (argv.length < 2) {
			_log.error("Usage : Java RoadNameAbbreviator <Abbreviation Rules File> <Sample File>");
			System.exit(0);
		} else {
			GlideRoadNameAbbreviator rn_abbr = new GlideRoadNameAbbreviator(argv[0]);
			rn_abbr.doit(argv[1]);
		}
	}

	private void doit(String samplefile) {
		BufferedReader br = openFile(samplefile);
		String cur_line;

		try {
			while ((cur_line = br.readLine()) != null) {
				_log.debug(cur_line + "\t" + abbreviate(cur_line));
			}
		} catch (Exception e) {
			_log.error(e);
		}

		closeFile(br);
	}

	public GlideRoadNameAbbreviator(String filename) {

		AbbreToken_HTable = new Hashtable<String, AbbreToken>();
		BufferedReader br = openFile(filename);
		String cur_line;

		try {
			while ((cur_line = br.readLine()) != null) {
				StringTokenizer fields = new StringTokenizer(cur_line, ",");

				String original_token = (fields.nextToken()).trim();
				String abbreviated_token = (fields.nextToken()).trim();
				String expway_token = (fields.nextToken()).trim();
				boolean is_expway = (expway_token.compareTo("E") == 0);

				StringTokenizer sub_fields = new StringTokenizer(original_token, " ");
				int num_subfields = sub_fields.countTokens();
				String cat_str = sub_fields.nextToken();
				for (int i = 1; i < num_subfields; i++) {
					AddEntryToAbbrevTable(cat_str, " ", false, true);
					cat_str = cat_str + " " + sub_fields.nextToken();
				}

				if (is_expway) {
					// for an expressway, add one more obj to the table with the
					// abbreviation as the key. this caters for Rule 3.
					AddEntryToAbbrevTable(abbreviated_token, abbreviated_token, true, false);
				}
				AddEntryToAbbrevTable(original_token, abbreviated_token, is_expway, false);
			}
		} catch (Exception e) {
			_log.error(e);
		}

		closeFile(br);
	} // end of constructor

	/**
	 * @param roadname the road name to be abgreviated
	 * @return the abbreviated road name
	 */
	public String abbreviate(String roadname) {
		if (roadname == null) {
			return null;
		}

		String rn_trunc = RoadNameTrunc(roadname); // obey Rule 2.
		StringTokenizer fields = new StringTokenizer(rn_trunc, " \t");

		String accum_str = " ", toks = " ", tok1, toks_save;
		AbbreToken toks_obj;
		boolean toGetNext = true;

		loop_for_next_token: for (;;) {

			if (toGetNext) {
				if (!fields.hasMoreTokens()) {
					return accum_str.trim(); // the 1st chars are spaces.
				}
				toks = fields.nextToken().trim();
			}

			toks_obj = AbbreToken_HTable.get(toks);
			if (toks_obj == null) {
				accum_str = accum_str + " " + bigFirstChar(toks);
				toGetNext = true;
			} else {
				while (toks_obj.IS_FIRST_PORTION) {
					if (!fields.hasMoreTokens()) {
						return accum_str.trim() + " " + split_n_abbreviate(toks);
					}
					tok1 = fields.nextToken().trim();
					toks_save = toks;
					toks = toks + " " + tok1;
					toks_obj = AbbreToken_HTable.get(toks);
					if (toks_obj == null) {
						accum_str = accum_str + " " + split_n_abbreviate(toks_save);
						toks = tok1;
						toGetNext = false;
						continue loop_for_next_token;
					}
				}
				if (toks_obj.IS_EXPRESSWAY) {
					return toks_obj.ABBREVIATED; // Rule 3.
				}
				accum_str = accum_str + " " + toks_obj.ABBREVIATED;
				toGetNext = true;
			}
		}

	}
	/* END OF abbreviate() */

	/**
	 * This function splits a road name sub string into two strings. the first
	 * string is the first token contained in it. the second string is the
	 * remaining. separately abbreviate these two strings, then re-combine them.
	 * this function is called when a series of tokens with attribute of
	 * IS_FIRST_PORTION proves not followed by a token to form an abbreviateable
	 * string.
	 *
	 * an example : ------------ suppose we have following abbreviation rules
	 * defined : A B ---> p1 B C ---> p2 A B C D ---> p3 and now we try to
	 * abbreviate a road name "A B C X" : we fetch "A", find it IS_FIRST_PORTION; so
	 * we proceed to fetch B, find "A B" IS_FIRST_PORTION; so we fetch "C", find "A
	 * B C" IS_FIRST_PORTION; so we fetch "X", find "A B C X" is not found in
	 * abbreviation table; so we call this function to abbreviate "A B C". this
	 * function will return "A p2".
	 *
	 * NOTE : the function abbreviate() is indirectly recusively called through this
	 * function.
	 */
	private String split_n_abbreviate(String road_str) {
		String road_str1 = road_str.trim();
		String first_str, second_str;

		int ix = road_str1.indexOf(' ');
		if (ix == -1) {
			return abbreviate_one_token(road_str1);
		} else {
			first_str = road_str1.substring(0, ix);
			second_str = road_str1.substring(ix + 1);
			return abbreviate_one_token(first_str) + " " + abbreviate(second_str);
		}
	}
	/* END OF split_n_abbreviate() */

	private String abbreviate_one_token(String tok) {

		if (AbbreToken_HTable.containsKey(tok)) {
			AbbreToken tok_obj = AbbreToken_HTable.get(tok);
			if ((tok_obj.ABBREVIATED).compareTo(" ") == 0) {
				return bigFirstChar(tok);
			}
			return tok_obj.ABBREVIATED;
		} else {
			return bigFirstChar(tok);
		}
	}
	/* END OF abbreviate_one_tok() */

	private String bigFirstChar(String str) {
		if (str.length() <= 1) {
			return str.toUpperCase();
		}
		String str1 = str.substring(0, 1);
		String str2 = str.substring(1);
		return str1.toUpperCase() + str2.toLowerCase();
	}
	/* END OF bigFirstChar() */

	/**
	 * Before adding one entry to the abbreviation table, this function checks
	 * whether there is ambiguity first.
	 */
	private void AddEntryToAbbrevTable(String origStr, String abbrevStr, boolean isExpressway, boolean isFirstPortion) {
		if (AbbreToken_HTable.containsKey(origStr)) { // there is ambiguity found.
			AbbreToken tok_obj = AbbreToken_HTable.get(origStr);

			if (!tok_obj.IS_FIRST_PORTION && isFirstPortion) {
				tok_obj.IS_FIRST_PORTION = true;
			} else if (tok_obj.IS_FIRST_PORTION && !isFirstPortion) {
				tok_obj.ABBREVIATED = abbrevStr;
				tok_obj.IS_EXPRESSWAY = isExpressway;
			}
		} else {
			AbbreToken tok_obj = new AbbreToken();
			tok_obj.ABBREVIATED = abbrevStr;
			tok_obj.IS_EXPRESSWAY = isExpressway;
			tok_obj.IS_FIRST_PORTION = isFirstPortion;
			AbbreToken_HTable.put(origStr, tok_obj);
		}
	}
	/* END OF AddEntryToAbbrevTable() */

	/**
	 * This function caters for Rule 2.
	 */
	private String RoadNameTrunc(String roadname) {
		final int BIG_VALUE = 10000;
		int ast_ix, dash_ix, brace_ix, bracket_ix, ix;

		ast_ix = roadname.indexOf('*');
		dash_ix = roadname.indexOf('-');
		brace_ix = roadname.indexOf('(');
		bracket_ix = roadname.indexOf('[');
		if (ast_ix == -1) {
			ast_ix = BIG_VALUE;
		}
		if (dash_ix == -1) {
			dash_ix = BIG_VALUE;
		}
		if (brace_ix == -1) {
			brace_ix = BIG_VALUE;
		}
		if (bracket_ix == -1) {
			bracket_ix = BIG_VALUE;
		}
		ix = Math.min(ast_ix, Math.min(dash_ix, Math.min(brace_ix, bracket_ix)));

		if (ix == BIG_VALUE) {
			return roadname;
		}
		return roadname.substring(0, ix);

	}
	/* END OF RoadNameTrunc() */

	private BufferedReader openFile(String filename) {
		BufferedReader br;

		try {
			br = new BufferedReader(new InputStreamReader(new FileInputStream(filename)));
		} catch (Exception e) {
			_log.error(e);
			return null;
		}

		return br;
	}

	private void closeFile(BufferedReader br) {
		try {
			br.close();
		} catch (Exception e) {
			_log.error(e);
		}
	}

}

class AbbreToken {
	String ABBREVIATED;
	boolean IS_EXPRESSWAY;
	boolean IS_FIRST_PORTION;
}
