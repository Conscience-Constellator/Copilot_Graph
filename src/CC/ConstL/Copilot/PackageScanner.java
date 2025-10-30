package CC.ConstL.Copilot;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import java.util.stream.Stream;

public class PackageScanner
{
	// Regex to capture "package com.example.foo;"
	private static final Pattern PACKAGE_PATTERN =
		Pattern.compile("^\\s*package\\s+([\\w\\.]+)\\s*;");

	/**
	 * Walks rootDir looking for .java files, extracts package names.
	 */
	public static Set<String> scanPackages(Path rootDir)throws IOException
	{
		Set<String> packages=new HashSet<>();

		try(Stream<Path> files=Files.walk(rootDir))
		{
			files.filter(p -> p.toString().endsWith(".java"))
				 .forEach(p ->
				 {
					try
					{
						String pkg = readPackage(p);
						if(pkg!=null){packages.add(pkg);}
					}
					catch(IOException e)
					{
						System.err.println("Failed to read "+p+": "+e);
					}
				 });
		}

		return packages;
	}

	/**
	 * Reads the first package statement in a .java file.
	 * Returns null if none found.
	 */
	private static String readPackage(Path javaFile) throws IOException {
		for (String line : Files.readAllLines(javaFile)) {
			Matcher m = PACKAGE_PATTERN.matcher(line);
			if (m.find()) {
				return m.group(1);
			}
		}
		return null;
	}

	/**
	 * Reports packages present in srcPackages but missing from constellation.
	 */
	public static List<String> Find_Misng(
		Set<String> constellation,
		Set<String> srcPackages)
	{
		List<String> missing = new ArrayList<>();
		for (String pkg : srcPackages)
		{
			if(!constellation.contains(pkg))
			{missing.add(pkg);}
		}
		return missing;
	}

	public static void main(String[] args)throws IOException
	{
		Path srcRoot = Paths.get("src/main/java");
		Set<String> srcPkgs = scanPackages(srcRoot);

		// this would come from your existing constellation registry
		Set<String> constellation = Set.of(
			"com.myapp.core",
			"com.myapp.utils"
		);

		List<String> missing = Find_Misng(constellation, srcPkgs);
		missing.forEach(pkg -> System.out.println("Missing: "+pkg));
	}
}
