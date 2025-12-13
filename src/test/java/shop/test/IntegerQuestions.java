package shop.test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Random;

import org.testng.annotations.Test;

public class IntegerQuestions {

	@Test
	public void findmaxORminnumberinalist() {

		int[] num = { 12, 6, 7, 18, 21, 3, 8 };

		int temp = 0;

		for (int i = 0; i < num.length; i++) {

			for (int j = i + 1; j < num.length; j++) {
				if (num[i] > num[j])

				{
					temp = num[i];
					num[i] = num[j];
					num[j] = temp;
				}

			}
		}

		for (int i = 0; i < num.length; i++) {
			System.out.print(num[i] + " ");
		}
		// System.out.println(num);
	}

	@Test
	public void findmaxORminnumbert() {

		int[] num = { 12, 6, 7, 18, 21, 3, 8, 40, 0 };

		int max = num[0];
		int min = num[0];

		for (int i = 0; i < num.length; i++) {

			if (num[i] > max) {
				max = num[i];
			}
			if (num[i] < min) {
				min = num[i];
			}
		}

		System.out.println("Minmum number is : " + min + " Maximum number is : " + max);

		// System.out.println(num);
	}

	@Test
	public void secondLargestNumber() {
		int lag = 0;
		int sl = 0;

		int[] num = { 10, 20, 11, 18, 78, 67, 98, 34 };

		for (int n : num) {
			if (n > lag) {
				sl = lag;
				lag = n;
			} else if (n > sl && n != lag) {
				lag = n; // update 2nd smallest
			}
			String.valueOf(n);
			// String s = " Jaikr Is Greate";
			// Integer.parseInt(s);
		}
		System.out.println(sl);
	}

	@Test
	public void primeNumber() {
		int[] num = { 10, 20, 23, 17, 40 };

		for (int n : num) {
			boolean flag = true;
			if (n <= 1) {
				flag = false;
			}

			else {
				for (int i = 2; i < n; i++) {
					if (n % i == 0) {

						flag = false;
						break;
					}
				}
			}

			if (flag) {
				System.out.println("Num is prime :" + n);
			} else {
				System.out.println("Num is not Prime :" + n);
			}
		}
	}

	@Test
	public void misssingNumberOnArray() {
		int[] num = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12 };
		int n = 12;

		int actualSum = n * (n + 1) / 2;
		int expSum = 0;

		for (int a : num) {
			expSum = a + expSum;
		}

		int number;
		number = actualSum - expSum;
		System.out.println(number);
	}

	@Test
	public void duplicateNumberInAnArray() {
		int[] num = { 50, 10, 20, 20, 309, 30, 40, 50 };

		for (int i = 0; i < num.length; i++) {
			for (int j = i + 1; j < num.length; j++) {
				if (num[i] == num[j] && i != j) {
					System.out.println("Duplicate Number is :" + num[j]);
				}
			}
		}

	}

//19. Write a program to reverse an Integer (123 -> 321).
	@Test
	public void reverseNumber() {
		int n = 123;
		int rev = 0;
		// int num = 0;
		int rem;

		while (n > 0) {
			rem = n % 10;
			rev = (rev * 10) + rem;
			n = n / 10;

		}

		System.out.println(rev);
	}

	@Test
	public void numberIsPallanDrom() {
		int num = 1201;

		int n = num;

		int rem;
		int rev = 0;

		while (n > 0) {
			rem = n % 10;
			rev = (rev * 10) + rem;
			n = n / 10;
		}

		if (rev == num) {
			System.out.println("Number is pallandrom :" + num);
		} else {
			System.out.println("Number is not pallandrom :" + num);
		}
	}

	@Test
	public void sumOfTheDigit() {
		int n = 118323;
		int num = n;
		int rem;
		int sum = 0;
		while (n > 0) {
			rem = n % 10;
			n = n / 10;
			sum = rem + sum;
		}
		System.out.println(sum);
	}

	@Test
	public void convertIntoToDoubleOrDoubleToInt() {
		int n = 123;
		double d = n;
		double m = 1233.4d;
		int mm = (int) m;
		System.out.println(mm);

	}

	@Test
	public void randomStringGenration() {
		Random r = new Random();
		int num = r.nextInt(900) + 100;
		System.out.println(num);

	}

	@Test
	public void checkRepatedNumber() {

		HashMap<Integer, Integer> map = new HashMap();
		int[] num = { 10, 20, 30, 10, 10, 40, 50, 60, 70, 70, 40 };

		for (int n : num) {
			if (map.containsKey(n)) {
				map.put(n, map.getOrDefault(n, 0) + 1);

			} else {
				map.put(n, 1);

			}
		}
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " and here the value :" + entry.getValue());
		}
	}

	@Test
	public void secondHighestNumber() {
		int[] num = { 30, 78, 77, 10, 20, 30, 40, 50, 60 };
		// int highest =Integer.MAX_VALUE;
		// int secondHighest =Integer.MAX_VALUE;

		int highest = 0;
		int secondHighest = 0;
		for (int n : num) {
			if (n > highest) {
				secondHighest = highest;
				highest = n;
			} else if (n > secondHighest && n != secondHighest)

			{
				secondHighest = n;
			}
		}
		System.out.println(" We have two number is :" + secondHighest + " and :" + highest);
	}

	@Test
	public void fibnociServies() {
		int n = 100;
		int i = 0;
		int j = 1;
		System.out.print(" " + i + " " + j + " ");
		int sum = 0;
		while (i < 100) {
			sum = i + j;
			System.out.print(sum + " ");
			i = j;
			j = sum;
		}
	}

	@Test
	public void numberIsArmstrng() {
		int n = 153;
		int m = n;
		int sum = 0;
		int squr = 0;
		String s = String.valueOf(m);
		for (char c : s.toCharArray()) {
			squr = (int) c;

			sum = sum + (squr * squr);

		}
		System.out.println(sum);
		if (squr == n) {
			System.out.println(" Number is armstrng :" + n);
		} else {
			System.out.println("number is not armstrng :" + n);
		}
	}

	@Test
	public void numberIsArmstrng2() {
		int n = 370;
		int temp = n;
		int rem = 0;
		int sum = 0;

		while (temp > 0) {
			rem = temp % 10;
			sum += Math.pow(rem, 3);
			temp = temp / 10;
		}
		if (sum == n) {
			System.out.println(" Number is armstrng :" + n);
		} else {
			System.out.println("number is not armstrng :" + n);
		}
	}

	@Test
	public void swapNumberWithoutUsingThirdVariable() {
		int a = 20;
		int b = 30;

		a = b - a;
		b = b - a;
		a = b + a;

		System.out.println(a + "  " + b);
	}

	@Test
	public void findMaximumandMinmum() {
		int[] n = { 60, 50, 27, 36, 69, 10, 44 };

		int max = n[0];
		int min = n[0];

		for (int i = 1; i < n.length; i++) {
			if (n[i] > max) {
				max = n[i];
			}
			if (n[i] < min) {
				min = n[i];
			}
		}

		System.out.println(max + " is max and minmun :" + min);
	}

	@Test
	public void productDigitInANumber() {
		int a = 234;
		int temp = a;
		int rem = 0;
		int multi = 1;
		while (temp > 0) {
			rem = temp % 10;
			multi = multi * rem;
			temp = temp / 10;
		}
		System.out.println(multi);
	}

	@Test
	public void countEvenandOddDigit() {
		int a = 208734;
		int temp = a;
		int rem = 0;
		int evenCount = 0;
		int oddCount = 0;
		while (temp > 0) {
			rem = temp % 10;

			if (rem % 2 == 0) {
				evenCount++;
			} else {
				oddCount++;

			}
			temp = temp / 10;
		}
		System.out.println("Even Count is :" + evenCount + " Odd Count is :" + oddCount);
	}

	@Test
	public void countAccurencyOfTheNumber() {
		String s = "1213415652";
		HashMap<Integer, Integer> map = new HashMap();
		for (int n : s.toCharArray()) {
			int m = n;
			System.out.println(n);
			map.put(n, map.getOrDefault(n, 0) + 1);
		}

		System.out.println(map);

		System.out.println(map.get(49));
		;
	}

	@Test
	public void firstrepatedAndFirstNoRepatedNumber() {
		int[] num = { 10, 20, 20, 10, 40, 50, 40, 50, 30 };

		HashMap<Integer, Integer> map = new HashMap();

		for (int n : num) {

			map.put(n, map.getOrDefault(n, 0) + 1);
		}

		int fr = 0;
		int nr = 0;

		for (int n : num) {

			if (map.get(n) > 1 && fr == 0) {
				fr = n;

			}
			if (map.get(n) == 1 && nr == 0) {
				nr = n;
			}

			if (fr == 0 && nr == 0) {
				break;
			}
		}
		System.out.println("first repated :" + fr + " Non Reapted :" + nr);
	}

	@Test
	public void firstNonRepated() {

		int[] num = { 10, 20, 20, 10, 30, 40, 50, 40, 50, 30 };

		for (int i = 0; i < num.length; i++) {
			boolean flag = true;

			for (int j = 0; j < num.length; j++) {
				if (i != j && num[i] == num[j]) {
					flag = false;
				}
			}

			if (flag) {
				System.out.println("Non repated number is :" + num[i]);
			} else {
				System.out.println("Every number is replated ");
			}
		}

	}

	@Test
	public void removeDuplicateFromArray() {
		int[] num = { 10, 20, 30, 40, 30, 50, 10, 20, 50, 60, 70 };
		int k = 0;
		int[] temp = new int[num.length];

		for (int i = 0; i < num.length; i++) {
			boolean isDuplicate = false;
			for (int j = 0; j < k; j++) {
				if (num[i] == temp[j]) {
					isDuplicate = true;
					break;
				}
			}

			if (!isDuplicate) {
				temp[k] = num[i];
				k++;
			}
		}

		for (int n : temp) {
			System.out.print(n + " ");
		}
	}

	@Test
	public void run2() {

		int[] num = { 10, 20, 30, 40, 50, 60, 70, 90, 80, 140, 10, 20, 30, 40, 50 };

		int[] num2 = { 22, 20, 30, 44, 55, 60, 65, 70, 20, 100 };

		int l = num2.length;
		int l2 = num.length;
		int k = 0;
		int[] comman = new int[l2];

		for (int i = 0; i < l2; i++) {
			boolean isDuplicate = false;

			for (int j = 0; j < l; j++) {

				int a = num[i];
				int b = num2[j];

				if (num[i] == num2[j]) {
					isDuplicate = true;
					for (int x = 0; x < k; x++) {

						if (comman[x] == num[i]) {
							isDuplicate = false;
							break;
						}
					}
				}

				if (isDuplicate) {
					comman[k] = num[i];
					k++;
					isDuplicate = false;

				}
			}
		}

		for (int n : comman) {
			System.out.print(n + " ");
		}

	}

	// Replace negative numbers with 0 from an array
	@Test
	public void replcaenegativeNumBerWithZero() {
		int[] num = { 10, 20, 30, 40, 50, 60, 70, 90, 80, 140, 10, -20, -30, -40, -50 };

		int[] temp = num;

		for (int i = 0; i < num.length; i++) {
			if (num[i] < 0) {
				temp[i] = 0;
			} else if (num[i] > 0) {
				temp[i] = num[i];
			}
		}

		for (int n : temp) {
			System.out.print(n + " ");
		}
	}

	@Test
	public void replaceNegativeNumberWithZero() {

		int[] num = { 10, 20, 30, 40, 50, 60, 70, 90, 80, 140, 10, -20, -30, -40, -50 };

		for (int i = 0; i < num.length; i++) {
			if (num[i] < 0) {
				num[i] = 0;
			}
		}

		for (int n : num) {
			System.out.print(n + " ");
		}
	}

	// 27. Move all zeroes to end of array (without sorting)

	@Test
	public void moveAllZeroToEnd() {
		int[] num = { 10, 0, 20, 0, 30, 0, 40, 0, 50, 0, 60, 70, 90, 80, 140 };
		int len = num.length;
		int[] temp = new int[len];
		int zeroCount = 0;
		int k = 0;

		for (int i = 0; i < len; i++) {
			boolean flag = true;
			if (num[i] == 0) {
				flag = false;
				zeroCount++;
				// break;
			}

			if (flag) {
				temp[k] = num[i];
				k++;
			}
		}
		for (int j = len - zeroCount; j < len; j++) {
			temp[j] = 0;
		}

		for (int n : temp) {
			System.out.print(n + " ");
		}
	}

	// 28. Rotate array left (cyclic rotation)
	@Test
	public void rotateArray() {
		int[] num = { 10, 20, 30, 40, 50, 60, 70 };

		int temp = 0;
		int len = num.length;
		for (int i = 0; i < len - 1; i++) {
			if (i == 0) {
				temp = num[i];
			}
			num[i] = num[i + 1];

		}
		num[len - 1] = temp;
		for (int n : num) {
			System.out.print(n + " ");
		}

//		temp = num[0];
//		num[0]= num[num.length-1];
//		num[num.length-1] = temp;

	}

	// 28. Rotate array right (cyclic rotation)
	@Test
	public void rotateArray2() {
		int[] num = { 10, 20, 30, 40, 50, 60, 70 };

		int temp = 0;
		int len = num.length;

		for (int i = len - 1; i > 0; i--) {
			if (i == len - 1) {
				temp = num[i];
			}
			num[i] = num[i - 1];

		}
		num[0] = temp;
		for (int n : num) {
			System.out.print(n + " ");
		}

	}

	// Find pair of numbers whose sum is X (Two-sum logic)
	@Test
	public void targetSum()
	{
		int[] num = { 10, 20, 30, 40, 50, 60, 70 };
		int x = 70;
        int len = num.length;
		
		for (int i = 0; i <len; i++) 
		{
			for( int j = i+1;j<len; j++)
			{
				if (num[i]+num[j]==x)
				{
			System.out.println("we have " + i+" pair :"+ num[i]+" second pair " + num[j]+ " Count is :"+ (x));
				}
			}
		}
		
	}
	
	@Test
	public void mergeTwoSortedArray()
	{
		int[] num = { 10, 20, 30, 40, 50, 60, 70 };
		int [] num2 = {80,90,100};
		int len1 = num.length;
		int len2 = num2.length;
		
		int []temp = new int[len1+len2];
		for (int i =0;i<len1;i++)
		{
			temp[i]=num[i];
		}
		int j =len1;
			int i=0;
			while(i<len2)
			{
			temp[j]=num2[i];
			j++;
			i++;
			
			}
		
		
		for (int n : temp) {
			System.out.print(n + " ");
		}
	}
	
	@Test
	public void mergeTwoSortedArray2()
	{
		 int[] num = {10, 30, 50};
		    int[] num2 = {20, 40, 60};
		int len1 = num.length;
		int len2 = num2.length;
		
		int i = 0,j=0,k =0;
		int []temp = new int [len1+len2];
		
		while(i<len1 && j<len2)
		{
	int a=		num[i];
	int b=		num2 [j];
			if(num[i]<num2[j])
			{
				temp[k++]=num[i++];
			}
			else
			{
				temp[k++] =num2[j++];
			}
			
		}
		 while (i < len1) {
		        temp[k++] = num[i++];
		    }

		    // Step 3: Add remaining elements from num2
		    while (j < len2) {
		        temp[k++] = num2[j++];
		    }
		for (int n : temp) {
			System.out.print(n + " ");
		}
	}

	
	@Test
	public void reverseAnArrayWithoutUsingextraRaay()
	{
		int[] num = { 10, 20, 30, 40, 50, 60, 70 };
		int len1 = num.length;
		int i = len1-1;
		int j =0;
		int temp=0;
		while(i>0)
		{
			if(i !=j)
			{
				temp=num[j];
				num[j]=num[i];
				num[i]=temp;
				i--;j++;
			}
			//break;
			
			if(j==i)
			{
				break;
			}
		}
		for (int n : num) {
			System.out.print(n + " ");
		}
	}
	
	//32. Find longest consecutive sequence in an array
	@Test
	public void findLongestConsecutiveSequenceInArray()
	{
		int []num = {1,4,3,6,8,9,12,17};
		Arrays.sort(num);
		int len1 = num.length;
	
		int count =1;
		int max =1;
		for (int i =1;i<len1;i++)
		{
			int a =num[i];
			if (num[i]==num[i-1])
			{
				continue;
			}
			
			
			if(num[i]==num[i-1]+1)
			{
				count++;
			}
			else
			{
				if(count>max)
				{
					max =count;
				}
				count =1;
			}
			
		}
		
		if(count>max)
		{
			max =count;
		}
		
		
		System.out.println("here we have longest consecuitve "+max);
	}
	
	@Test
	public void greaterAndSmallerNumber()
	{
		int []num = {1,4,3,6,8,9,12,17};
		
		int x =9;
		
		int len1 = num.length;
		
		int min =0;
		int max =0;
		for (int i =0;i<len1;i++)
		{
			int a = num[i];
			if (num[i]<x )
			{
				min++;
			}
			else
			{
				max++;
			}
			
		}
		System.out.println("we have max numbr is "+max +"Min  number is "+min);
	}
	
	@Test
	public void verifyTwoArrayAreEqualOrNot()
	{
		int num [] = {1,2,3,4,5};
		int num2 []= {1,3,3,4,5};
		
		int len1 = num.length;
		int len2 = num2.length;
		int count =0;
		if (len1 != len2)
		{
			System.out.println("Arrays lenth is not  equal");
			
		}
		else
		{
			for (int i =0;i<len1;i++)
			{
				if(num[i] == num2[i])
				{
					count++;
				}
				else
				{
					System.out.println("Arrays are not equal ");
				}
			}
		}
		System.out.println(count);
	}
	
	@Test
	public void extractNumber()
	{
		String s = "Price = Rs. 1,234";
	System.out.println(s.replaceAll("[^=+.,]", " "));	
//		String s2 = s.substring(s.indexOf("s.")+2).replace(",", "").trim();
//		//String s3 = s2.replace(",","");
//		System.out.println(s2);
//		int n = Integer.parseInt(s2);
//		System.out.println(n);
	}
}