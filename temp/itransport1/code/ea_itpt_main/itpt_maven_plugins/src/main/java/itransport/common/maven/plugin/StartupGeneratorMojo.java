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
import java.io.FileWriter;
import java.util.Iterator;

import org.apache.maven.model.Dependency;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.project.MavenProject;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.Velocity;


/**
 * Goal which touches a timestamp file.
 *
 * @goal generate-startup-script
 * 
 * @phase generate-sources
 */
public class StartupGeneratorMojo
    extends AbstractMojo
{
    /**
     * Location of the file.
     * @parameter expression="${project.build.directory}/generated-package/startup"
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
     * @parameter scriptTemplate="${generate-startup-script.scriptTemplate}"
     * @required 
     */
    private String scriptTemplate;
    
    public void execute()
        throws MojoExecutionException
    {

    	// Initialize Velocity 
    	Velocity.addProperty(Velocity.RESOURCE_LOADER, "file");
//		Velocity.setProperty("runtime.log", outputDirectory+"/velocity.log");
    	Velocity.setProperty("file.resource.loader.path", "");    	
      	Velocity.init();

      	
      	// Search for the template file
    	Template template = null;
     	try
    	{
    	   template = Velocity.getTemplate(scriptTemplate);
       	}
    	catch( Exception e )
    	{
    	   throw new MojoExecutionException("The script template \""+scriptTemplate+"\" could not be loaded :",e);
    	}
 
    	// Calculate the classpath
    	String classpath = "$IT_HOME/jar/"+project.getArtifactId()+"-"+project.getVersion()+".jar";
    	for (Iterator<Dependency> it = project.getDependencies().iterator(); it.hasNext();) {
        	Dependency dependency = it.next();
    		if ("compile".equalsIgnoreCase(dependency.getScope()) ) {
    			if(dependency.getGroupId().startsWith("itransport")) {
    				classpath+= ":$IT_HOME/jar/"+dependency.getArtifactId()+"-"+dependency.getVersion()+".jar";
    			} else {
    				classpath+= ":$IT_HOME/lib/"+dependency.getArtifactId()+"-"+dependency.getVersion()+".jar";
    			}
    		}
    	}
    	getLog().info("Calculated classpath:"+classpath);
    	
    	VelocityContext context = new VelocityContext();
    	context.put( "calculatedClasspath", classpath );

    	String outputFileName = null;
    	try
    	{
    		outputFileName = outputDirectory +
    		scriptTemplate.substring(
    				scriptTemplate.lastIndexOf("/"),
    				scriptTemplate.lastIndexOf(".")
    					);
    			
    		getLog().info("Generating file : "+outputFileName +"...");
    		File file = new File(outputFileName);
    		file.getParentFile().mkdirs();
	       	FileWriter fw = new FileWriter(file);
	    	template.merge( context, fw );
	    	fw.close();

    	}
    	catch( Exception e )
    	{
     	   throw new MojoExecutionException("Error generating the script file \""+outputFileName+"\" :",e);
     	}
    }
 }
