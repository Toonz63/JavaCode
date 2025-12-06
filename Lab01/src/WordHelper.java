// Phoenix Toon
public class WordHelper {
	private static final String VOWELS = "aeiou";
	public static String[] sortByVowels(String[] words) {
		String[] copy = copyOf(words);
		insertionSort(copy, WordHelper::countVowels);
		return copy;
	}
	public static String[] sortByConsonants(String[] words) {
		String[] copy = copyOf(words);
		insertionSort(copy, WordHelper::countConsonants);
		return copy;
	}
	public static String[] sortByLength(String[] words) {
		String[] copy = copyOf(words);
		insertionSort(copy, s -> s.length());
		return copy;
	}
	private interface IntKey {
		int apply(String s);
	}
	private static void insertionSort(String[] arr, IntKey keyFn) {
		for (int i = 1; i < arr.length; i++) {
			String cur = arr[i];
			int curKey = keyFn.apply(cur);
			int j = i - 1;
			while (j >= 0) {
				int prevKey = keyFn.apply(arr[j]);
				if (prevKey > curKey) {
					arr[j + 1] = arr[j];
					j--;
				} else if (prevKey == curKey && greaterIgnoreCase(arr[j], cur)) {
					arr[j + 1] = arr[j];
					j--;
				} else {
					break;
				}
			}
			arr[j + 1] = cur;
		}
	}
	private static boolean greaterIgnoreCase(String a, String b) {
		return a.compareToIgnoreCase(b) > 0;
	}
	private static int countVowels(String s) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			char ch = Character.toLowerCase(s.charAt(i));
			if (VOWELS.indexOf(ch) >= 0) count++;
		}
		return count;
	}
	private static int countConsonants(String s) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			char ch = Character.toLowerCase(s.charAt(i));
			if (ch >= 'a' && ch <= 'z' && 
					VOWELS.indexOf(ch) < 0) count++;
		}
		return count;
	}
	private static String[] copyOf(String[] src) {
		if (src == null) return null;
		String[] out = new String[src.length];
		for (int i = 0; i < src.length; i++) out[i] = src[i];
		return out;
	}
}

