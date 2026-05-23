package com.super_admin_erp.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Data_matching_functions {

	
	public static String extractValue(String text, String regex) {
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
//            return matcher.group(1).trim();
            return matcher.group(0).trim();
        }
        return "Not found";
    }
	
	public static String extractValueMultipleLine(String text, String regex) {
        Pattern pattern = Pattern.compile(regex, Pattern.DOTALL);
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
//            return matcher.group(1).trim();
            return matcher.group(0).trim();
        }
        return "Not found";
    }

	
	
//	Extracting to and from
	public static StringBuffer extractBetweenPatterns(String input, String start, String end,String prefixToAdd,String targetPattern) {
		
		
//        List<String> results = new ArrayList<>();
        
        Pattern pattern = Pattern.compile(
            Pattern.quote(start) + "(.*?)" + Pattern.quote(end),
            Pattern.DOTALL
        );
        
     // Pattern to find blocks between markers
        Pattern blockPattern = Pattern.compile(
                Pattern.quote(start) + "(.*?)" + Pattern.quote(end),
                Pattern.DOTALL
            );
        
     // Pattern to find target strings within blocks
        Pattern targetStringPattern = Pattern.compile(
            "(" + Pattern.quote(targetPattern) + ")"
        );
        
        Matcher blockMatcher = blockPattern.matcher(input);
        StringBuffer result = new StringBuffer();
        
        int count=0;
        while (blockMatcher.find()) {
            String blockContent = blockMatcher.group(1);
            
            // Add prefix to each target string in the block
            Matcher targetMatcher = targetStringPattern.matcher(blockContent);
            StringBuffer processedBlock = new StringBuffer();
            
            while (targetMatcher.find()) {
                targetMatcher.appendReplacement(processedBlock, 
                    Matcher.quoteReplacement((prefixToAdd+""+(++count) )+ targetMatcher.group(1)));
            }
            targetMatcher.appendTail(processedBlock);
            
            // Reconstruct the full block with processed content
            String processedFullBlock = start + processedBlock.toString() + end;
            blockMatcher.appendReplacement(result, Matcher.quoteReplacement(processedFullBlock));
        }
        blockMatcher.appendTail(result); 
        List arr= Arrays.stream(result.toString().split(prefixToAdd))
                .collect(Collectors.toList());
        
//        System.out.println("Processed output:\n" + result.toString());
        
        
        
//        Matcher matcher = pattern.matcher(input);
//        while (matcher.find()) {
//            results.add(matcher.group(1).trim());
//        }
//        return results;
        
        return result;
//        return arr;
    }
	
	
	
	 public static String prefixRepeatedWords(String text, String targetWord, String prefixBase) {
	        if (text == null || targetWord == null || prefixBase == null) {
	            return text;
	        }

	        StringBuilder result = new StringBuilder();
	        int index = 0;
	        int counter = 1;

	        while (index < text.length()) {
	            int foundIndex = text.indexOf(targetWord, index);
	            if (foundIndex == -1) {
	                result.append(text.substring(index)); // append the rest
	                break;
	            }

	            // Append text before the found word
	            result.append(text.substring(index, foundIndex));
	            // Append the prefix + word
	            result.append(prefixBase).append(counter).append("_").append(targetWord);

	            // Update the index and counter
	            index = foundIndex + targetWord.length();
	            counter++;
	        }

	        return result.toString();
	    }
	

	 public static String prefixDynamicLabels(String text, String prefixBase) {
	        if (text == null || prefixBase == null) {
	            return text;
	        }

	        // Regex breakdown:
	        // (?<=^|\\s)         - lookbehind to ensure we start at line start or after a space
	        // \\|?               - optional pipe at the beginning
	        // [A-Za-z0-9 ]+?     - the actual label (letters, numbers, spaces)
	        // \\s*:              - colon with optional space before it
	        Pattern pattern = Pattern.compile("(\\|?[A-Za-z0-9 ]+?)\\s*:");

	        Matcher matcher = pattern.matcher(text);
	        StringBuffer result = new StringBuffer();
	        int counter = 1;

	        while (matcher.find()) {
	            String original = matcher.group();
	            String replacement = prefixBase + counter + "_" + original.trim();
	            matcher.appendReplacement(result, Matcher.quoteReplacement(replacement));
	            counter++;
	        }
	        matcher.appendTail(result);
	        return result.toString();
	    }
	 
	 
	 
	 public static String prefixRepeatedLabels(String input, String prefixBase) {
	        StringBuilder finalResult = new StringBuilder();
	        String[] lines = input.split("\\r?\\n");
	        int globalCounter = 1;

	        // Regex to match labels like: |Product Name :, |Brand :, Brand : etc.
	        Pattern labelPattern = Pattern.compile("(\\|?[A-Za-z &]+?)\\s*:");

	        for (String line : lines) {
	            Matcher matcher = labelPattern.matcher(line);
	            Map<String, Integer> seenInLine = new HashMap<>();
	            StringBuffer modifiedLine = new StringBuffer();

	            while (matcher.find()) {
	                String fullLabel = matcher.group(0); // e.g., "|Product Name :"
	                String normalizedLabel = matcher.group(1).trim(); // remove space, e.g., "Product Name"

	                // Count occurrences of this label in the line
	                seenInLine.put(normalizedLabel, seenInLine.getOrDefault(normalizedLabel, 0) + 1);

	                if (seenInLine.get(normalizedLabel) > 1) {
	                    // Add prefix only for 2nd+ occurrences
	                    String replacement = prefixBase + globalCounter + normalizedLabel + ":";
	                    globalCounter++;
	                    matcher.appendReplacement(modifiedLine, Matcher.quoteReplacement(replacement));
	                } else {
	                    matcher.appendReplacement(modifiedLine, Matcher.quoteReplacement(fullLabel));
	                }
	            }
	            matcher.appendTail(modifiedLine);
	            finalResult.append(modifiedLine).append("\n");
	        }

	        return finalResult.toString();
	    }
	 
	 
	 
	 
	 public static String processText(String input, String prefixBase) {
	        StringBuilder result = new StringBuilder();
	        String[] lines = input.split("\\r?\\n");

	        int globalCounter = 1;

	        // Regex: Match labels like |Product Name : or Brand : (optional pipe, optional space, ends with :)
	        Pattern labelPattern = Pattern.compile("(\\|?[A-Za-z &]+?)\\s*:");

	        for (String line : lines) {
	            Matcher matcher = labelPattern.matcher(line);
	            Map<String, Integer> labelCount = new HashMap<>();
	            StringBuffer processedLine = new StringBuffer();

	            while (matcher.find()) {
	                String fullMatch = matcher.group(0); // e.g. "|Product Name :"
	                String labelText = matcher.group(1).trim(); // Normalize to "Product Name"

	                // Count label appearances in the line
	                int count = labelCount.getOrDefault(labelText, 0) + 1;
	                labelCount.put(labelText, count);

	                if (count > 1) {
	                    // Prefix SKx for 2nd or later appearances
	                    String replacement = prefixBase + globalCounter + labelText + ":";
	                    globalCounter++;
	                    matcher.appendReplacement(processedLine, Matcher.quoteReplacement(replacement));
	                } else {
	                    // Leave first occurrence untouched
	                    matcher.appendReplacement(processedLine, Matcher.quoteReplacement(fullMatch));
	                }
	            }

	            matcher.appendTail(processedLine);
	            result.append(processedLine).append("\n");
	        }

	        System.out.println(result);
	        
	        return result.toString();
	    }
	 
	public static String extractText(String input, String start, String end, String prefixToAdd,
			String textToMatch) {
		
		if (input == null || start == null || end == null) {
			return "";
		}
		// Escape special regex characters in delimiters
        String regex = Pattern.quote(start) + "(.*?)" + Pattern.quote(end);
        Pattern pattern = Pattern.compile(regex, Pattern.DOTALL);
        Matcher matcher = pattern.matcher(input);

        
//        if (textToMatch != null && !textToMatch.isEmpty() && 
//                extractedText.contains(wordToFind)) {
//                // 3. Add prefix to the word
//                return extractedText.replace(wordToFind, prefixToAdd + wordToFind);
//            }
        
        
        
        if (matcher.find()) {
            return matcher.group(1).trim(); // Return first match
        }

        return ""; // No match found
	}
	
	
	public static String extractBetween(String text, String startMarker, String endMarker) {
        if (text == null || startMarker == null || endMarker == null) {
            return null;
        }

        int startIndex = text.indexOf(startMarker);
        if (startIndex == -1) {
            return null; // start marker not found
        }

        int endIndex = text.indexOf(endMarker, startIndex + startMarker.length());
        if (endIndex == -1) {
            return null; // end marker not found
        }

        // Include the start marker text, optional: remove it if not needed
        return text.substring(startIndex, endIndex).trim();
    }

}
