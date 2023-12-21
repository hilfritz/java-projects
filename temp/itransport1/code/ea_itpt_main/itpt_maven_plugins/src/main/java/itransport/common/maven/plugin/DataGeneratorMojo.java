package itransport.common.maven.plugin;

/*
 * Copyright 2001-2005 The Apache Software Foundation.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.util.Iterator;
import java.util.Properties;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.project.MavenProject;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.Velocity;


/**
 *
 * @goal generate-data-properties
 * 
 * @phase generate-sources
 */
public class DataGeneratorMojo
extends AbstractMojo
{
	/**
	 * Location of the file.
	 * @parameter expression="${project.build.directory}/generated-package/data"
	 * @required
	 */
	private File outputDirectory;

	/**
	 * Maven Project.
	 * @parameter expression="${project}"
	 * @required
	 */
	private MavenProject project;


	/**
	 * Location of the file.
	 * @parameter dataTemplate="${generate-data-properties.dataTemplate}"
	 * @required
	 */
	private String dataTemplate;

	/**
	 * Fallback enabled.
	 * @parameter fallbackEnabled="${generate-data-properties.fallbackEnabled}"
	 */
	private boolean fallbackEnabled;

	/**
	 * Fallback properties file override values.
	 * @parameter fallbackPropertiesFileName="${generate-data-properties.fallbackPropertiesFileName}"
	 */
	private String fallbackPropertiesFileName;

	public void execute()
	throws MojoExecutionException
	{

		// Initialize Velocity 
		Velocity.addProperty(Velocity.RESOURCE_LOADER, "file");
		Velocity.setProperty("file.resource.loader.path", "");
		Velocity.init();


		// Search for the template file
		Template template = null;
		try
		{
			template = Velocity.getTemplate(dataTemplate);
		}
		catch( Exception e )
		{
			throw new MojoExecutionException("The data template \""+dataTemplate+"\" could not be loaded :",e);
		}

		// Load the environment properties
		for (Iterator<Object> it = project.getProperties().keySet().iterator(); it.hasNext(); ) {
			String prop = (String)it.next();

			if (prop.startsWith("env-data.")) {

				if (prop.startsWith("env-data.")) {
					getLog().info("Generating data for "+prop+" environment");
					getLog().info("Fallback enabled : "+fallbackEnabled );

					// Generate plateform mode config file
					String outputFileName = outputDirectory + "-"+prop.substring(prop.lastIndexOf(".")+1)+
					dataTemplate.substring(
							dataTemplate.lastIndexOf("/"),
							dataTemplate.lastIndexOf(".")
					);

					Properties penv = new Properties();
					String propertiesFileName = (String)project.getProperties().get(prop);
					loadProperties(penv, new String[]{propertiesFileName});

					generateFile(template, outputFileName, penv);

					if (fallbackEnabled) {

						// Generate fallback mode config file
						outputFileName = outputDirectory +"-"+prop.substring(prop.lastIndexOf(".")+1)+ "/fallback/"+
						dataTemplate.substring(
								dataTemplate.lastIndexOf("/"),
								dataTemplate.lastIndexOf(".")
						);
	
						penv = new Properties();
						propertiesFileName = (String)project.getProperties().get(prop);
						loadProperties(penv, new String[]{propertiesFileName, fallbackPropertiesFileName});
	
						generateFile(template, outputFileName, penv);
					} 
				}
			}
		}
	}
	
	private Properties loadProperties (Properties prop, String[] filenames) throws MojoExecutionException {

		String filename = null;
		try {
			for (int i=0; i <filenames.length; i++) {
				filename = filenames[i];
				Properties p = new Properties();
				p.load(new FileInputStream(filename));
				prop.putAll(p);
			}
			
			for (Object key : prop.keySet() ) {
				getPropertyValue(prop, (String)key);
			}
			return prop;

		} catch( Exception e ) {
			throw new MojoExecutionException("Error loading properties file \""+filename+"\" :",e);
		}
	}

	private void generateFile (Template template, String outputFileName, Properties penv) throws MojoExecutionException {

		try	{
				VelocityContext context = new VelocityContext(penv);

				getLog().info("Generating file : "+outputFileName );
	    		File file = new File(outputFileName);
	    		file.getParentFile().mkdirs();
				FileWriter fw = new FileWriter(file);
				template.merge( context, fw );
				fw.close();

		} catch( Exception e ) {
			throw new MojoExecutionException("Error generating the script file \""+outputFileName+"\" :",e);
		}
	}
	

	private String getPropertyValue (Properties prop, String key) {
		String value = (String)prop.get(key);
		if (value != null && value.startsWith("$")) {
			value = getPropertyValue(prop, value.substring(1));
			if (value != null) {
				prop.put(key, value);
			}
		} 
		return (String)prop.get(key);
	}
	
	
}
