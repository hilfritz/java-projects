import java.lang.reflect.Field;

public class TestIntrospect {

	public static void main(String[] args) throws Exception {

		Obj o = new Obj();
		o.s = 1;
		o.a = "ca marche";

		for (Field f : o.getClass().getDeclaredFields()) {
			System.out.println(f.getName());
			System.out.println(f.get(o).getClass());
			System.out.println(f.get(o));
		}

	}

}
