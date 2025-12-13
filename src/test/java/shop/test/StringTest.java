package shop.test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class StringTest {

	@Test
	public void remove_duplicate_characters() {
		String s = "Hello buddy hi";
		StringBuilder sb = new StringBuilder();
		boolean[] seen = new boolean[256];
		for (char c : s.toCharArray()) {
			if (!seen[c]) {
				sb.append(c);
				seen[c] = true;
			}
		}
		System.out.println(sb);
	}

	@Test
	public void Count_the_number_of_vowels() {

		String s = "Hey Nirmal i am not going to call you";
		StringBuilder sb = new StringBuilder();

		String vowel = "aeiou";

		for (char c : s.toCharArray()) {

			if (true) {

			}

		}
		WebElement ele;
	}

	@Test
	public void stringIsPallondrom() {
		ArrayList<String> al = new ArrayList();

		al.add("savita");
		al.add("poop");

		for (String text : al) {
			char[] ch = text.toCharArray();
			int length1 = text.length();
			// System.out.println(length1);
			String rev = "";
			for (int i = length1 - 1; i >= 0; i--) {
				System.out.println(ch[i]);
				rev = rev + ch[i];

			}

			if (rev.equals(text)) {
				System.out.println("String is pallondrom :" + rev);
			} else {
				System.out.println("String is not pallonrom :" + rev);
			}
		}

	}

	@Test
	public void nonRepatedString() {
		LinkedHashMap<Character, Integer> ss = new LinkedHashMap();

		String s1 = "hello papa hello mummy";
		char[] ch = s1.toCharArray();
		for (int i = 0; i < s1.length(); i++) {
			char c = ch[i];
			if (!ss.containsKey(c)) {
				int j = i + 1;

				ss.put(c, j);
			} else {
				System.out.println("Duplicate vlaue :" + c);
			}
		}
		System.out.println("Here is the map :" + ss.entrySet());

	}

	@Test
	public void firstNonRepatingChar() {
		LinkedHashMap<Character, Integer> ss = new LinkedHashMap();
		String s = "my name is Jaikr";

		char[] ch = s.toCharArray();
		for (char c : ch) {
			ss.put(c, ss.getOrDefault(c, 0) + 1);
		}

		for (char c1 : ss.keySet()) {
			if (ss.get(c1) == 1) {
				System.out.println("Our non repated carachter is :" + c1);
				return;
			}
		}
	}

	@Test
	public void countFrequencyOfTheCharacther() {
		LinkedHashMap<Character, Integer> ss = new LinkedHashMap();
		String s = "myyr name iss Jaikrsrr";

		for (char c : s.toCharArray()) {
			if (ss.containsKey(c)) {
				ss.put(c, ss.getOrDefault(c, 0) + 1);
			} else {
				ss.put(c, 1);
			}
		}
		for (Map.Entry<Character, Integer> e : ss.entrySet()) {
			System.out.println(e.getKey() + " ====>  " + e.getValue());
		}

		System.out.println(ss);
	}

	@Test
	public void compareString() {

		String text = "Hihi there Hi Jaikr re Hi Shubhiam re ";
		String comVal = "hi";
		char[] c = text.toCharArray();
		int len = text.length();
		int len2 = comVal.length();
		int count = 0;

		for (int i = 0; i < len - len2; i++) {

			String res = "";
			for (int j = 0; j < len2; j++) {

				res = res + c[i + j];

				if (res.equalsIgnoreCase(comVal)) {
					count++;
				}

			}
			// res = "";
		}
		System.out.println(count);

	}

	@Test
	public void countHiSubstring() {
		String text = "Hihi there Hi Jaikr re Hi Shubhiam re";
		String comVal = "Hi";

		int count = 0;
		int index = 0;

		text = text.toLowerCase(); // for case-insensitive
		comVal = comVal.toLowerCase();

		while ((index = text.indexOf(comVal, index)) != -1) {
			count++;
			index = index + 1; // move only 1 step to allow overlapping
		}

		System.out.println("Total count of '" + comVal + "' = " + count);
	}

	@Test
	public void diffrentChar() {
		String s = " 12hi438745iu^%^%&^*&dfkjASDJ";
		int numberCOunt = 0;
		int capitalLetterCount = 0;
		int smallLetterCount = 0;
		int sepcalCharCount = 0;
		for (char c : s.toCharArray()) {

			int assci = c;

			if (assci >= 48 && assci <= 57) {
				// System.out.println("value of the number is :"+c +" and ascci code is
				// :"+assci);
				numberCOunt++;
			}

			else if (assci >= 65 && assci <= 90) {
				System.out.println("value of the capital alphabet is :" + c + " and ascci code is :" + assci);
				capitalLetterCount++;
			}

			else if (assci >= 97 && assci <= 122) {
				// System.out.println("value of the small alphabet is :"+c +" and ascci code is
				// :"+assci);
				smallLetterCount++;
			}

			else {
				// System.out.println("value of the specialChar is :"+c +" and ascci code is
				// :"+assci);
				sepcalCharCount++;
			}

		}
		System.out.println("count of number is :" + numberCOunt);
		System.out.println("count of captalLetter is :" + capitalLetterCount);
		System.out.println("count of  smallLetter is :" + smallLetterCount);
		System.out.println("count of  specialChar is :" + sepcalCharCount);
	}

	@Test
	public void removeExtraSpaces() {
		String s = "is there any restroom in this phenix mall";

		String m = s.replace(" ", "");
		System.out.println(s);
		System.out.println(m);
	}

	@Test
	public void longestWordOfTheString() {
		String s = "Smaeer has a veryGood programing skill ";

		ArrayList al = new ArrayList();
		LinkedHashMap<String, Integer> map = new LinkedHashMap();

		int ll = 0;
		String longestWord = "";
		String[] mod = s.split(" ");

		for (String sss : mod) {
			System.out.println(sss);
			int l = sss.length();
			if (ll < l) {
				ll = l;
				longestWord = sss;
			}

			map.put(sss, l);
		}

		System.out.println("longestWord In the String is :" + longestWord + " and length is :" + ll);
	}

	@Test
	public void stringContainsOnlyRegix() {
		String str = "1109 String onlt456 contians 2233745985 in this String **&&^$%$";

		String s1 = "";

		for (char c : str.toCharArray()) {
			int assci = c;
			if (c >= 48 && c <= 57) {
				s1 = s1 + c;
			}
		}

		System.out.println(s1);
	}

	@Test
	public void replaceString() {
		String s = "Hello World Hello";
		
		String s2 = s.substring(0,1);
		System.out.println(s2);
		String target = "Hello";
		String replacement = "Hi";

		String result = s.substring(0, s.indexOf(target)) + replacement
				+ s.substring(s.indexOf(target), target.length());
		System.out.println(result);
	}

	@Test
	public void replaceTring2()
	{
		String s = "HiHi there Hi Jaikr re Hi Shubhiam re";
        String target = "Hi";
        String replacement = "By";

        String result = "";
        int len1 = s.length();
        int len2 = target.length();
        int i = 0;
        
        while(i<len1)
        {
        	if (i <= len1 - len2 && s.substring(i, i + len2).equals(target))
        {
	result = result+replacement;
	i=i+len2;
         }
        else
        {
        	result = result+s.charAt(i);
        	i++;
        }
        }
        System.out.println(result);
	}
}