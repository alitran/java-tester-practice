# Lời giải 50 bài tập Java — hai cách

Mỗi bài có cách làm dễ hình dung trước, rồi đến cách làm tối ưu hơn. Các độ phức tạp được ghi theo kích thước dữ liệu đầu vào. Đặt các phương thức vào một lớp Java và thêm import sau đây:

```java
import java.util.*;
```

Một số bài có hai cách với cùng độ phức tạp tiệm cận; phần tối ưu tập trung khi đó vào bộ nhớ hoặc hằng số thời gian. Các phương thức thay đổi trực tiếp mảng/lưới đầu vào khi ghi rõ.

## Easy — 35 bài

### 1. Two Sum

**Cách 1 — Thử mọi cặp, `O(n²)` thời gian, `O(1)` bộ nhớ:** dễ kiểm tra từng cặp.

```java
static int[] twoSumBrute(int[] nums, int target) {
    for (int i = 0; i < nums.length; i++)
        for (int j = i + 1; j < nums.length; j++)
            if (nums[i] + nums[j] == target) return new int[]{i, j};
    return new int[0];
}
```

**Cách 2 — HashMap, `O(n)` thời gian, `O(n)` bộ nhớ:** lưu số đã gặp và chỉ số của nó; với mỗi `x`, tra `target - x`.

```java
static int[] twoSumHash(int[] nums, int target) {
    Map<Integer, Integer> seen = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        int need = target - nums[i];
        if (seen.containsKey(need)) return new int[]{seen.get(need), i};
        seen.put(nums[i], i);
    }
    return new int[0];
}
```

### 2. Đảo ngược chuỗi ký tự

**Cách 1 — Tạo mảng ngược rồi chép lại, `O(n)` thời gian, `O(n)` bộ nhớ.**

```java
static void reverseStringCopy(char[] s) {
    char[] reversed = new char[s.length];
    for (int i = 0; i < s.length; i++) reversed[i] = s[s.length - 1 - i];
    System.arraycopy(reversed, 0, s, 0, s.length);
}
```

**Cách 2 — Đổi hai đầu, `O(n)` thời gian, `O(1)` bộ nhớ:** chỉ cần duyệt nửa mảng.

```java
static void reverseStringInPlace(char[] s) {
    for (int left = 0, right = s.length - 1; left < right; left++, right--) {
        char tmp = s[left]; s[left] = s[right]; s[right] = tmp;
    }
}
```

### 3. Kiểm tra chuỗi đối xứng

**Cách 1 — Làm sạch rồi đảo chuỗi, `O(n)` thời gian và bộ nhớ.**

```java
static boolean isPalindromeClean(String s) {
    String clean = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase(Locale.ROOT);
    return clean.contentEquals(new StringBuilder(clean).reverse());
}
```

**Cách 2 — Hai con trỏ, `O(n)` thời gian, `O(1)` bộ nhớ:** bỏ qua ký tự không phải chữ/số và so sánh chữ thường.

```java
static boolean isPalindromePointers(String s) {
    int l = 0, r = s.length() - 1;
    while (l < r) {
        while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
        while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
        if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
        l++; r--;
    }
    return true;
}
```

### 4. FizzBuzz

**Cách 1 — Kiểm tra từng số, `O(n)` thời gian, `O(n)` bộ nhớ kết quả.**

```java
static List<String> fizzBuzzBasic(int n) {
    List<String> out = new ArrayList<>();
    for (int i = 1; i <= n; i++) {
        if (i % 15 == 0) out.add("FizzBuzz");
        else if (i % 3 == 0) out.add("Fizz");
        else if (i % 5 == 0) out.add("Buzz");
        else out.add(String.valueOf(i));
    }
    return out;
}
```

**Cách 2 — Ghép theo từng điều kiện, `O(n)` thời gian:** vẫn cần tạo mọi kết quả, nên không thể nhanh hơn `O(n)`.

```java
static List<String> fizzBuzzJoined(int n) {
    List<String> out = new ArrayList<>(n);
    for (int i = 1; i <= n; i++) {
        StringBuilder word = new StringBuilder();
        if (i % 3 == 0) word.append("Fizz");
        if (i % 5 == 0) word.append("Buzz");
        out.add(word.length() == 0 ? Integer.toString(i) : word.toString());
    }
    return out;
}
```

### 5. Tìm giá trị lớn nhất

**Cách 1 — Sắp xếp bản sao, `O(n log n)` thời gian, `O(n)` bộ nhớ.**

```java
static int findMaxSort(int[] nums) {
    int[] copy = nums.clone();
    Arrays.sort(copy);
    return copy[copy.length - 1];
}
```

**Cách 2 — Duyệt một lượt, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int findMaxScan(int[] nums) {
    int max = nums[0];
    for (int x : nums) if (x > max) max = x;
    return max;
}
```

### 6. Tìm cả nhỏ nhất và lớn nhất

**Cách 1 — Hai lượt duyệt, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int[] findMinMaxTwoPasses(int[] nums) {
    int min = nums[0], max = nums[0];
    for (int x : nums) if (x < min) min = x;
    for (int x : nums) if (x > max) max = x;
    return new int[]{min, max};
}
```

**Cách 2 — Cập nhật cả hai trong một lượt, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int[] findMinMaxOnePass(int[] nums) {
    int min = nums[0], max = nums[0];
    for (int i = 1; i < nums.length; i++) {
        if (nums[i] < min) min = nums[i];
        if (nums[i] > max) max = nums[i];
    }
    return new int[]{min, max};
}
```

### 7. Đếm số lần xuất hiện

**Cách 1 — Duyệt và đếm trực tiếp, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int countOccurrencesBasic(int[] nums, int target) {
    int count = 0;
    for (int x : nums) if (x == target) count++;
    return count;
}
```

**Cách 2 — Stream, `O(n)` thời gian:** biểu diễn ngắn hơn, nhưng không giảm độ phức tạp so với vòng lặp.

```java
static int countOccurrencesStream(int[] nums, int target) {
    return (int) Arrays.stream(nums).filter(x -> x == target).count();
}
```

### 8. Xóa phần tử trùng trong mảng đã sắp xếp

**Cách 1 — LinkedHashSet, `O(n)` thời gian và `O(n)` bộ nhớ:** giữ lại thứ tự gặp đầu tiên.

```java
static int removeDuplicatesSet(int[] nums) {
    Set<Integer> unique = new LinkedHashSet<>();
    for (int x : nums) unique.add(x);
    int i = 0;
    for (int x : unique) nums[i++] = x;
    return i;
}
```

**Cách 2 — Hai con trỏ, `O(n)` thời gian, `O(1)` bộ nhớ:** vì mảng đã sắp xếp, chỉ ghi khi gặp giá trị mới.

```java
static int removeDuplicatesPointers(int[] nums) {
    if (nums.length == 0) return 0;
    int write = 1;
    for (int read = 1; read < nums.length; read++)
        if (nums[read] != nums[write - 1]) nums[write++] = nums[read];
    return write;
}
```

### 9. Dồn số 0 về cuối

**Cách 1 — Tạo mảng phụ, `O(n)` thời gian và `O(n)` bộ nhớ:** chép số khác 0 trước, phần còn lại mặc định là 0.

```java
static void moveZeroesCopy(int[] nums) {
    int[] out = new int[nums.length];
    int i = 0;
    for (int x : nums) if (x != 0) out[i++] = x;
    System.arraycopy(out, 0, nums, 0, nums.length);
}
```

**Cách 2 — Ghi số khác 0 tại chỗ, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static void moveZeroesInPlace(int[] nums) {
    int write = 0;
    for (int x : nums) if (x != 0) nums[write++] = x;
    while (write < nums.length) nums[write++] = 0;
}
```

### 10. Gộp hai mảng đã sắp xếp

**Cách 1 — Nối rồi sắp xếp, `O((m+n) log(m+n))` thời gian, `O(m+n)` bộ nhớ.**

```java
static int[] mergeSort(int[] a, int[] b) {
    int[] out = new int[a.length + b.length];
    System.arraycopy(a, 0, out, 0, a.length);
    System.arraycopy(b, 0, out, a.length, b.length);
    Arrays.sort(out);
    return out;
}
```

**Cách 2 — Hai con trỏ, `O(m+n)` thời gian, `O(m+n)` cho mảng kết quả.**

```java
static int[] mergeSorted(int[] a, int[] b) {
    int[] out = new int[a.length + b.length];
    int i = 0, j = 0, k = 0;
    while (i < a.length && j < b.length)
        out[k++] = a[i] <= b[j] ? a[i++] : b[j++];
    while (i < a.length) out[k++] = a[i++];
    while (j < b.length) out[k++] = b[j++];
    return out;
}
```

### 11. Tìm kiếm nhị phân

**Cách 1 — Duyệt tuyến tính, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int binarySearchLinear(int[] nums, int target) {
    for (int i = 0; i < nums.length; i++) if (nums[i] == target) return i;
    return -1;
}
```

**Cách 2 — Chia đôi khoảng tìm kiếm, `O(log n)` thời gian, `O(1)` bộ nhớ.**

```java
static int binarySearchFast(int[] nums, int target) {
    int l = 0, r = nums.length - 1;
    while (l <= r) {
        int m = l + (r - l) / 2;
        if (nums[m] == target) return m;
        if (nums[m] < target) l = m + 1;
        else r = m - 1;
    }
    return -1;
}
```

### 12. Ký tự đầu tiên không lặp

**Cách 1 — Với mỗi ký tự, đếm lại toàn chuỗi, `O(n²)` thời gian, `O(1)` bộ nhớ.**

```java
static int firstUniqCharBrute(String s) {
    for (int i = 0; i < s.length(); i++) {
        int count = 0;
        for (int j = 0; j < s.length(); j++) if (s.charAt(i) == s.charAt(j)) count++;
        if (count == 1) return i;
    }
    return -1;
}
```

**Cách 2 — Đếm trước rồi tìm, `O(n)` thời gian, `O(1)` bộ nhớ** (bảng 26 chữ cái thường).

```java
static int firstUniqCharCount(String s) {
    int[] freq = new int[26];
    for (int i = 0; i < s.length(); i++) freq[s.charAt(i) - 'a']++;
    for (int i = 0; i < s.length(); i++) if (freq[s.charAt(i) - 'a'] == 1) return i;
    return -1;
}
```

### 13. Chuỗi ngoặc hợp lệ

**Cách 1 — Xóa cặp ngoặc khớp nhiều lần, tối đa `O(n²)` thời gian, `O(n)` bộ nhớ.**

```java
static boolean validBracketsReplace(String s) {
    String old;
    do {
        old = s;
        s = s.replace("()", "").replace("[]", "").replace("{}", "");
    } while (!s.equals(old));
    return s.isEmpty();
}
```

**Cách 2 — Stack, `O(n)` thời gian, `O(n)` bộ nhớ.**

```java
static boolean validBracketsStack(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (char c : s.toCharArray()) {
        if (c == '(') stack.push(')');
        else if (c == '[') stack.push(']');
        else if (c == '{') stack.push('}');
        else if (stack.isEmpty() || stack.pop() != c) return false;
    }
    return stack.isEmpty();
}
```

### 14. Kiểm tra hai chuỗi là hoán vị ký tự

**Cách 1 — Sắp xếp rồi so sánh, `O(n log n)` thời gian, `O(n)` bộ nhớ.**

```java
static boolean isAnagramSort(String s, String t) {
    if (s.length() != t.length()) return false;
    char[] a = s.toCharArray(), b = t.toCharArray();
    Arrays.sort(a); Arrays.sort(b);
    return Arrays.equals(a, b);
}
```

**Cách 2 — Đếm ký tự, `O(n)` thời gian, `O(1)` bộ nhớ** (chỉ gồm chữ thường a–z).

```java
static boolean isAnagramCount(String s, String t) {
    if (s.length() != t.length()) return false;
    int[] freq = new int[26];
    for (int i = 0; i < s.length(); i++) { freq[s.charAt(i) - 'a']++; freq[t.charAt(i) - 'a']--; }
    for (int x : freq) if (x != 0) return false;
    return true;
}
```

### 15. Đảo thứ tự các từ

**Cách 1 — Tách từ rồi ghép ngược, `O(n)` thời gian và bộ nhớ.**

```java
static String reverseWordsSplit(String s) {
    String trimmed = s.trim();
    if (trimmed.isEmpty()) return "";
    String[] words = trimmed.split("\\s+");
    StringBuilder out = new StringBuilder();
    for (int i = words.length - 1; i >= 0; i--) {
        if (out.length() > 0) out.append(' ');
        out.append(words[i]);
    }
    return out.toString();
}
```

**Cách 2 — Quét từ cuối chuỗi, `O(n)` thời gian, `O(n)` cho kết quả:** không cần tạo mảng các từ.

```java
static String reverseWordsScan(String s) {
    StringBuilder out = new StringBuilder();
    int i = s.length() - 1;
    while (i >= 0) {
        while (i >= 0 && Character.isWhitespace(s.charAt(i))) i--;
        if (i < 0) break;
        int end = i;
        while (i >= 0 && !Character.isWhitespace(s.charAt(i))) i--;
        if (out.length() > 0) out.append(' ');
        out.append(s, i + 1, end + 1);
    }
    return out.toString();
}
```

### 16. Tiền tố chung dài nhất

**Cách 1 — Thu ngắn tiền tố từng bước, `O(S)` thời gian, `O(1)` bộ nhớ phụ.** `S` là tổng số ký tự.

```java
static String commonPrefixShrink(String[] strs) {
    String prefix = strs[0];
    for (int i = 1; i < strs.length; i++) {
        while (!strs[i].startsWith(prefix)) prefix = prefix.substring(0, prefix.length() - 1);
        if (prefix.isEmpty()) return "";
    }
    return prefix;
}
```

**Cách 2 — So sánh theo từng cột ký tự, `O(S)` thời gian, `O(1)` bộ nhớ phụ.** Dừng ngay khi khác nhau.

```java
static String commonPrefixVertical(String[] strs) {
    for (int i = 0; i < strs[0].length(); i++) {
        char c = strs[0].charAt(i);
        for (int j = 1; j < strs.length; j++)
            if (i == strs[j].length() || strs[j].charAt(i) != c) return strs[0].substring(0, i);
    }
    return strs[0];
}
```

### 17. Chuyển số La Mã thành số nguyên

**Cách 1 — So sánh với ký tự kế tiếp, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int romanValue(char c) {
    switch (c) {
        case 'I': return 1; case 'V': return 5; case 'X': return 10;
        case 'L': return 50; case 'C': return 100; case 'D': return 500;
        default: return 1000;
    }
}

static int romanToIntForward(String s) {
    int total = 0;
    for (int i = 0; i < s.length(); i++) {
        int v = romanValue(s.charAt(i));
        if (i + 1 < s.length() && v < romanValue(s.charAt(i + 1))) total -= v;
        else total += v;
    }
    return total;
}
```

**Cách 2 — Quét từ phải qua trái, `O(n)` thời gian, `O(1)` bộ nhớ.** Mỗi ký tự nhỏ hơn giá trị lớn nhất đã thấy bị trừ.

```java
static int romanToIntBackward(String s) {
    int total = 0, maxSeen = 0;
    for (int i = s.length() - 1; i >= 0; i--) {
        int v = romanValue(s.charAt(i));
        if (v < maxSeen) total -= v;
        else { total += v; maxSeen = v; }
    }
    return total;
}
```

### 18. Cộng một vào số dạng mảng

**Cách 1 — Sao chép rồi truyền số dư, `O(n)` thời gian, `O(n)` bộ nhớ.**

```java
static int[] plusOneCopy(int[] digits) {
    int[] out = digits.clone();
    for (int i = out.length - 1; i >= 0; i--) {
        if (out[i] < 9) { out[i]++; return out; }
        out[i] = 0;
    }
    int[] result = new int[digits.length + 1];
    result[0] = 1;
    return result;
}
```

**Cách 2 — Chỉ cấp mảng lớn hơn khi tràn, `O(n)` thời gian, bộ nhớ kết quả `O(n)`.**

```java
static int[] plusOneCompact(int[] digits) {
    int i = digits.length - 1;
    while (i >= 0 && digits[i] == 9) i--;
    if (i < 0) {
        int[] out = new int[digits.length + 1]; out[0] = 1;
        return out;
    }
    int[] out = digits.clone();
    out[i]++;
    for (int j = i + 1; j < out.length; j++) out[j] = 0;
    return out;
}
```

### 19. Tìm số bị thiếu

**Cách 1 — Đánh dấu số đã thấy, `O(n)` thời gian, `O(n)` bộ nhớ.**

```java
static int missingNumberMarked(int[] nums) {
    boolean[] seen = new boolean[nums.length + 1];
    for (int x : nums) seen[x] = true;
    for (int i = 0; i < seen.length; i++) if (!seen[i]) return i;
    return -1;
}
```

**Cách 2 — XOR các chỉ số và giá trị, `O(n)` thời gian, `O(1)` bộ nhớ.** Các cặp giống nhau triệt tiêu.

```java
static int missingNumberXor(int[] nums) {
    int result = nums.length;
    for (int i = 0; i < nums.length; i++) result ^= i ^ nums[i];
    return result;
}
```

### 20. Kiểm tra có phần tử trùng

**Cách 1 — So sánh mọi cặp, `O(n²)` thời gian, `O(1)` bộ nhớ.**

```java
static boolean containsDuplicateBrute(int[] nums) {
    for (int i = 0; i < nums.length; i++)
        for (int j = i + 1; j < nums.length; j++)
            if (nums[i] == nums[j]) return true;
    return false;
}
```

**Cách 2 — HashSet, `O(n)` thời gian trung bình, `O(n)` bộ nhớ.**

```java
static boolean containsDuplicateSet(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    for (int x : nums) if (!seen.add(x)) return true;
    return false;
}
```

### 21. Giao của hai mảng

**Cách 1 — So sánh cặp và loại trùng, `O(mn)` thời gian.**

```java
static int[] intersectionBrute(int[] a, int[] b) {
    Set<Integer> result = new LinkedHashSet<>();
    for (int x : a) for (int y : b) if (x == y) result.add(x);
    return result.stream().mapToInt(Integer::intValue).toArray();
}
```

**Cách 2 — HashSet, `O(m+n)` thời gian trung bình, `O(m)` bộ nhớ.**

```java
static int[] intersectionSet(int[] a, int[] b) {
    Set<Integer> values = new HashSet<>();
    for (int x : a) values.add(x);
    Set<Integer> result = new HashSet<>();
    for (int x : b) if (values.contains(x)) result.add(x);
    return result.stream().mapToInt(Integer::intValue).toArray();
}
```

### 22. Xoay mảng sang phải

**Cách 1 — Tạo mảng mới, `O(n)` thời gian và bộ nhớ.**

```java
static void rotateCopy(int[] nums, int k) {
    int n = nums.length;
    if (n == 0) return;
    int[] out = new int[n];
    for (int i = 0; i < n; i++) out[(i + k % n) % n] = nums[i];
    System.arraycopy(out, 0, nums, 0, n);
}
```

**Cách 2 — Đảo từng đoạn, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static void reverseRange(int[] a, int l, int r) {
    while (l < r) { int t = a[l]; a[l++] = a[r]; a[r--] = t; }
}

static void rotateReverse(int[] nums, int k) {
    int n = nums.length;
    if (n == 0) return;
    k %= n;
    reverseRange(nums, 0, n - 1);
    reverseRange(nums, 0, k - 1);
    reverseRange(nums, k, n - 1);
}
```

### 23. Tổng lớn nhất của đoạn con liên tiếp

**Cách 1 — Thử mọi đoạn con, `O(n²)` thời gian, `O(1)` bộ nhớ.**

```java
static int maxSubArrayBrute(int[] nums) {
    int best = nums[0];
    for (int i = 0; i < nums.length; i++) {
        int sum = 0;
        for (int j = i; j < nums.length; j++) {
            sum += nums[j];
            best = Math.max(best, sum);
        }
    }
    return best;
}
```

**Cách 2 — Kadane, `O(n)` thời gian, `O(1)` bộ nhớ:** tại mỗi vị trí, bắt đầu đoạn mới hoặc nối vào đoạn hiện tại.

```java
static int maxSubArrayKadane(int[] nums) {
    int current = nums[0], best = nums[0];
    for (int i = 1; i < nums.length; i++) {
        current = Math.max(nums[i], current + nums[i]);
        best = Math.max(best, current);
    }
    return best;
}
```

### 24. Leo cầu thang

**Cách 1 — Đệ quy thử bước 1 hoặc 2, `O(2^n)` thời gian, `O(n)` ngăn xếp.**

```java
static int climbStairsNaive(int n) {
    if (n <= 2) return n;
    return climbStairsNaive(n - 1) + climbStairsNaive(n - 2);
}
```

**Cách 2 — Cập nhật hai trạng thái, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int climbStairsDP(int n) {
    if (n <= 2) return n;
    int one = 1, two = 2;
    for (int i = 3; i <= n; i++) { int next = one + two; one = two; two = next; }
    return two;
}
```

### 25. Số Fibonacci thứ n

**Cách 1 — Đệ quy trực tiếp, `O(2^n)` thời gian, `O(n)` ngăn xếp.**

```java
static int fibNaive(int n) {
    if (n < 2) return n;
    return fibNaive(n - 1) + fibNaive(n - 2);
}
```

**Cách 2 — Tính từ nhỏ lên, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int fibIterative(int n) {
    int a = 0, b = 1;
    for (int i = 0; i < n; i++) { int next = a + b; a = b; b = next; }
    return a;
}
```

### 26. Tính giai thừa

**Cách 1 — Đệ quy, `O(n)` thời gian và `O(n)` ngăn xếp.**

```java
static long factorialRecursive(int n) {
    if (n <= 1) return 1;
    return n * factorialRecursive(n - 1);
}
```

**Cách 2 — Vòng lặp, `O(n)` thời gian, `O(1)` bộ nhớ:** tránh dùng ngăn xếp lời gọi hàm.

```java
static long factorialIterative(int n) {
    long result = 1;
    for (int i = 2; i <= n; i++) result *= i;
    return result;
}
```

### 27. Ước chung lớn nhất

**Cách 1 — Thử mọi ước đến số nhỏ hơn, `O(min(a,b))` thời gian, `O(1)` bộ nhớ.**

```java
static int gcdBrute(int a, int b) {
    if (a == 0) return b;
    if (b == 0) return a;
    int answer = 1;
    for (int i = 1; i <= Math.min(a, b); i++)
        if (a % i == 0 && b % i == 0) answer = i;
    return answer;
}
```

**Cách 2 — Thuật toán Euclid, `O(log(min(a,b)))` thời gian, `O(1)` bộ nhớ.**

```java
static int gcdEuclid(int a, int b) {
    while (b != 0) { int remainder = a % b; a = b; b = remainder; }
    return a;
}
```

### 28. Kiểm tra số nguyên tố

**Cách 1 — Thử các ước nhỏ hơn n, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static boolean isPrimeBrute(int n) {
    if (n < 2) return false;
    for (int i = 2; i < n; i++) if (n % i == 0) return false;
    return true;
}
```

**Cách 2 — Chỉ thử đến căn bậc hai, `O(√n)` thời gian, `O(1)` bộ nhớ.**

```java
static boolean isPrimeFast(int n) {
    if (n < 2) return false;
    for (int i = 2; i <= n / i; i++) if (n % i == 0) return false;
    return true;
}
```

### 29. Kiểm tra lũy thừa của hai

**Cách 1 — Chia liên tiếp cho 2, `O(log n)` thời gian, `O(1)` bộ nhớ.**

```java
static boolean isPowerOfTwoDivide(int n) {
    if (n <= 0) return false;
    while (n % 2 == 0) n /= 2;
    return n == 1;
}
```

**Cách 2 — Kiểm tra bit, `O(1)` thời gian và bộ nhớ:** số dương chỉ có một bit 1 khi là lũy thừa của hai.

```java
static boolean isPowerOfTwoBits(int n) {
    return n > 0 && (n & (n - 1)) == 0;
}
```

### 30. Căn bậc hai nguyên

**Cách 1 — Tăng dần đáp án, `O(√x)` thời gian, `O(1)` bộ nhớ.** Dùng `long` để tránh tràn khi bình phương.

```java
static int mySqrtLinear(int x) {
    int root = 0;
    while ((long) (root + 1) * (root + 1) <= x) root++;
    return root;
}
```

**Cách 2 — Tìm kiếm nhị phân, `O(log x)` thời gian, `O(1)` bộ nhớ.**

```java
static int mySqrtBinary(int x) {
    int l = 0, r = Math.min(x, 46340), answer = 0;
    while (l <= r) {
        int m = l + (r - l) / 2;
        if ((long) m * m <= x) { answer = m; l = m + 1; }
        else r = m - 1;
    }
    return answer;
}
```

### 31. Đếm nguyên âm

**Cách 1 — Kiểm tra từng ký tự trong chuỗi nguyên âm, `O(n)` thời gian.**

```java
static int countVowelsBasic(String s) {
    int count = 0;
    for (char c : s.toLowerCase(Locale.ROOT).toCharArray())
        if ("aeiou".indexOf(c) >= 0) count++;
    return count;
}
```

**Cách 2 — `switch`, `O(n)` thời gian, không tạo bản sao chữ thường.**

```java
static int countVowelsSwitch(String s) {
    int count = 0;
    for (char c : s.toCharArray()) {
        switch (Character.toLowerCase(c)) {
            case 'a': case 'e': case 'i': case 'o': case 'u': count++; break;
        }
    }
    return count;
}
```

### 32. Đếm tần suất ký tự

**Cách 1 — Với mỗi ký tự mới, đếm lại chuỗi, `O(n²)` thời gian, `O(k)` bộ nhớ.**

```java
static Map<Character, Integer> charFrequencyBrute(String s) {
    Map<Character, Integer> freq = new LinkedHashMap<>();
    for (char c : s.toCharArray()) {
        if (Character.isWhitespace(c) || freq.containsKey(c)) continue;
        int count = 0;
        for (char x : s.toCharArray()) if (x == c) count++;
        freq.put(c, count);
    }
    return freq;
}
```

**Cách 2 — HashMap một lượt, `O(n)` thời gian, `O(k)` bộ nhớ.**

```java
static Map<Character, Integer> charFrequencyMap(String s) {
    Map<Character, Integer> freq = new LinkedHashMap<>();
    for (char c : s.toCharArray())
        if (!Character.isWhitespace(c)) freq.merge(c, 1, Integer::sum);
    return freq;
}
```

### 33. Ghép hai chuỗi xen kẽ

**Cách 1 — Nối chuỗi bằng `+`, có thể tốn `O(n²)` thời gian do tạo nhiều chuỗi trung gian.**

```java
static String mergeAlternatelyBasic(String a, String b) {
    String out = "";
    int n = Math.max(a.length(), b.length());
    for (int i = 0; i < n; i++) {
        if (i < a.length()) out += a.charAt(i);
        if (i < b.length()) out += b.charAt(i);
    }
    return out;
}
```

**Cách 2 — `StringBuilder`, `O(n)` thời gian, `O(n)` bộ nhớ kết quả.**

```java
static String mergeAlternatelyBuilder(String a, String b) {
    StringBuilder out = new StringBuilder(a.length() + b.length());
    int n = Math.max(a.length(), b.length());
    for (int i = 0; i < n; i++) {
        if (i < a.length()) out.append(a.charAt(i));
        if (i < b.length()) out.append(b.charAt(i));
    }
    return out.toString();
}
```

### 34. Xóa một giá trị khỏi mảng

**Cách 1 — Gom vào danh sách mới rồi chép lại, `O(n)` thời gian và `O(n)` bộ nhớ.**

```java
static int removeElementList(int[] nums, int val) {
    List<Integer> kept = new ArrayList<>();
    for (int x : nums) if (x != val) kept.add(x);
    for (int i = 0; i < kept.size(); i++) nums[i] = kept.get(i);
    return kept.size();
}
```

**Cách 2 — Ghi đè tại chỗ, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int removeElementInPlace(int[] nums, int val) {
    int write = 0;
    for (int x : nums) if (x != val) nums[write++] = x;
    return write;
}
```

### 35. Tìm phần tử xuất hiện một lần

**Cách 1 — Đếm bằng HashMap, `O(n)` thời gian trung bình, `O(n)` bộ nhớ.**

```java
static int singleNumberMap(int[] nums) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int x : nums) freq.merge(x, 1, Integer::sum);
    for (int x : nums) if (freq.get(x) == 1) return x;
    return -1;
}
```

**Cách 2 — XOR, `O(n)` thời gian, `O(1)` bộ nhớ:** `x ^ x = 0`, còn `x ^ 0 = x`.

```java
static int singleNumberXor(int[] nums) {
    int answer = 0;
    for (int x : nums) answer ^= x;
    return answer;
}
```

## Medium — 10 bài

### 36. Top K phần tử xuất hiện nhiều nhất

**Cách 1 — Đếm rồi sắp xếp theo tần suất, `O(n + m log m)` thời gian, `O(m)` bộ nhớ.** `m` là số giá trị khác nhau.

```java
static int[] topKFrequentSort(int[] nums, int k) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int x : nums) freq.merge(x, 1, Integer::sum);
    List<Integer> values = new ArrayList<>(freq.keySet());
    values.sort((a, b) -> Integer.compare(freq.get(b), freq.get(a)));
    int[] out = new int[k];
    for (int i = 0; i < k; i++) out[i] = values.get(i);
    return out;
}
```

**Cách 2 — Min-heap kích thước k, `O(n + m log k)` thời gian, `O(m+k)` bộ nhớ.**

```java
static int[] topKFrequentHeap(int[] nums, int k) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int x : nums) freq.merge(x, 1, Integer::sum);
    PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.comparingInt(freq::get));
    for (int x : freq.keySet()) {
        heap.offer(x);
        if (heap.size() > k) heap.poll();
    }
    int[] out = new int[k];
    for (int i = k - 1; i >= 0; i--) out[i] = heap.poll();
    return out;
}
```

### 37. Chuỗi con dài nhất không có ký tự lặp

**Cách 1 — Mở rộng mọi vị trí bắt đầu với HashSet, `O(n²)` thời gian, `O(k)` bộ nhớ.**

```java
static int lengthOfLongestSubstringBrute(String s) {
    int best = 0;
    for (int start = 0; start < s.length(); start++) {
        Set<Character> seen = new HashSet<>();
        for (int end = start; end < s.length(); end++) {
            if (!seen.add(s.charAt(end))) break;
            best = Math.max(best, end - start + 1);
        }
    }
    return best;
}
```

**Cách 2 — Cửa sổ trượt và vị trí thấy gần nhất, `O(n)` thời gian, `O(k)` bộ nhớ.**

```java
static int lengthOfLongestSubstringWindow(String s) {
    Map<Character, Integer> last = new HashMap<>();
    int left = 0, best = 0;
    for (int right = 0; right < s.length(); right++) {
        char c = s.charAt(right);
        if (last.containsKey(c)) left = Math.max(left, last.get(c) + 1);
        last.put(c, right);
        best = Math.max(best, right - left + 1);
    }
    return best;
}
```

### 38. Tổng ba số bằng không

**Cách 1 — Thử mọi bộ ba, `O(n³)` thời gian, bộ nhớ phụ cho đáp án.** Sắp xếp mỗi bộ ba để loại kết quả trùng.

```java
static List<List<Integer>> threeSumBrute(int[] nums) {
    Set<String> keys = new HashSet<>();
    List<List<Integer>> out = new ArrayList<>();
    for (int i = 0; i < nums.length; i++)
        for (int j = i + 1; j < nums.length; j++)
            for (int k = j + 1; k < nums.length; k++)
                if ((long) nums[i] + nums[j] + nums[k] == 0) {
                    int[] triplet = {nums[i], nums[j], nums[k]};
                    Arrays.sort(triplet);
                    String key = triplet[0] + "," + triplet[1] + "," + triplet[2];
                    if (keys.add(key)) out.add(Arrays.asList(triplet[0], triplet[1], triplet[2]));
                }
    return out;
}
```

**Cách 2 — Sắp xếp rồi dùng hai con trỏ, `O(n²)` thời gian, `O(1)` bộ nhớ phụ ngoài kết quả.**

```java
static List<List<Integer>> threeSumFast(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> out = new ArrayList<>();
    for (int i = 0; i < nums.length - 2; i++) {
        if (i > 0 && nums[i] == nums[i - 1]) continue;
        int l = i + 1, r = nums.length - 1;
        while (l < r) {
            long sum = (long) nums[i] + nums[l] + nums[r];
            if (sum == 0) {
                out.add(Arrays.asList(nums[i], nums[l], nums[r]));
                int leftValue = nums[l], rightValue = nums[r];
                while (l < r && nums[l] == leftValue) l++;
                while (l < r && nums[r] == rightValue) r--;
            } else if (sum < 0) l++;
            else r--;
        }
    }
    return out;
}
```

### 39. Tích mảng ngoại trừ chính nó

**Cách 1 — Với mỗi vị trí nhân mọi phần tử còn lại, `O(n²)` thời gian, `O(n)` bộ nhớ cho kết quả.**

```java
static int[] productExceptSelfBrute(int[] nums) {
    int[] out = new int[nums.length];
    for (int i = 0; i < nums.length; i++) {
        int product = 1;
        for (int j = 0; j < nums.length; j++) if (i != j) product *= nums[j];
        out[i] = product;
    }
    return out;
}
```

**Cách 2 — Tích tiền tố/hậu tố, `O(n)` thời gian, `O(1)` bộ nhớ phụ ngoài kết quả.**

```java
static int[] productExceptSelfFast(int[] nums) {
    int n = nums.length;
    int[] out = new int[n];
    int prefix = 1;
    for (int i = 0; i < n; i++) { out[i] = prefix; prefix *= nums[i]; }
    int suffix = 1;
    for (int i = n - 1; i >= 0; i--) { out[i] *= suffix; suffix *= nums[i]; }
    return out;
}
```

### 40. Gom nhóm các từ đảo chữ

**Cách 1 — Sắp xếp ký tự để tạo khóa, `O(S log L)` gần đúng, cần khóa phụ.** `L` là độ dài từ dài nhất.

```java
static List<List<String>> groupAnagramsSort(String[] strs) {
    Map<String, List<String>> groups = new HashMap<>();
    for (String s : strs) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        groups.computeIfAbsent(new String(chars), key -> new ArrayList<>()).add(s);
    }
    return new ArrayList<>(groups.values());
}
```

**Cách 2 — Dùng tần suất 26 chữ cái làm khóa, `O(S)` thời gian, `O(S)` bộ nhớ.**

```java
static List<List<String>> groupAnagramsCount(String[] strs) {
    Map<String, List<String>> groups = new HashMap<>();
    for (String s : strs) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c - 'a']++;
        StringBuilder key = new StringBuilder();
        for (int x : count) key.append('#').append(x);
        groups.computeIfAbsent(key.toString(), x -> new ArrayList<>()).add(s);
    }
    return new ArrayList<>(groups.values());
}
```

### 41. Tìm kiếm trong mảng xoay

**Cách 1 — Duyệt tuyến tính, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int searchRotatedLinear(int[] nums, int target) {
    for (int i = 0; i < nums.length; i++) if (nums[i] == target) return i;
    return -1;
}
```

**Cách 2 — Tìm kiếm nhị phân, `O(log n)` thời gian, `O(1)` bộ nhớ:** mỗi lần ít nhất một nửa mảng vẫn có thứ tự.

```java
static int searchRotatedBinary(int[] nums, int target) {
    int l = 0, r = nums.length - 1;
    while (l <= r) {
        int m = l + (r - l) / 2;
        if (nums[m] == target) return m;
        if (nums[l] <= nums[m]) {
            if (nums[l] <= target && target < nums[m]) r = m - 1;
            else l = m + 1;
        } else {
            if (nums[m] < target && target <= nums[r]) l = m + 1;
            else r = m - 1;
        }
    }
    return -1;
}
```

### 42. Nhiệt độ cao hơn gần nhất

**Cách 1 — Tìm ngày nóng hơn kế tiếp bằng vòng lặp lồng, `O(n²)` thời gian, `O(n)` cho kết quả.**

```java
static int[] dailyTemperaturesBrute(int[] temperatures) {
    int n = temperatures.length;
    int[] wait = new int[n];
    for (int i = 0; i < n; i++)
        for (int j = i + 1; j < n; j++)
            if (temperatures[j] > temperatures[i]) { wait[i] = j - i; break; }
    return wait;
}
```

**Cách 2 — Stack đơn điệu lưu chỉ số, `O(n)` thời gian, `O(n)` bộ nhớ.**

```java
static int[] dailyTemperaturesStack(int[] temperatures) {
    int[] wait = new int[temperatures.length];
    Deque<Integer> stack = new ArrayDeque<>();
    for (int i = 0; i < temperatures.length; i++) {
        while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
            int old = stack.pop();
            wait[old] = i - old;
        }
        stack.push(i);
    }
    return wait;
}
```

### 43. Đếm số đảo

**Cách 1 — BFS với mảng visited, `O(RC)` thời gian và `O(RC)` bộ nhớ phụ.**

```java
static int numIslandsVisited(char[][] grid) {
    int rows = grid.length, cols = grid[0].length, islands = 0;
    boolean[][] seen = new boolean[rows][cols];
    int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
    for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) {
        if (grid[r][c] != '1' || seen[r][c]) continue;
        islands++;
        Queue<Integer> q = new ArrayDeque<>(); q.offer(r * cols + c); seen[r][c] = true;
        while (!q.isEmpty()) {
            int id = q.poll(), row = id / cols, col = id % cols;
            for (int d = 0; d < 4; d++) {
                int nr = row + dr[d], nc = col + dc[d];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols &&
                    grid[nr][nc] == '1' && !seen[nr][nc]) {
                    seen[nr][nc] = true; q.offer(nr * cols + nc);
                }
            }
        }
    }
    return islands;
}
```

**Cách 2 — Đánh dấu ngay trên lưới, `O(RC)` thời gian, tối đa `O(RC)` cho hàng đợi.** Lưới đầu vào bị đổi từ `'1'` sang `'0'`.

```java
static int numIslandsInPlace(char[][] grid) {
    int rows = grid.length, cols = grid[0].length, islands = 0;
    int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
    for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) {
        if (grid[r][c] != '1') continue;
        islands++;
        Queue<Integer> q = new ArrayDeque<>(); q.offer(r * cols + c); grid[r][c] = '0';
        while (!q.isEmpty()) {
            int id = q.poll(), row = id / cols, col = id % cols;
            for (int d = 0; d < 4; d++) {
                int nr = row + dr[d], nc = col + dc[d];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                    grid[nr][nc] = '0'; q.offer(nr * cols + nc);
                }
            }
        }
    }
    return islands;
}
```

### 44. Đổi tiền ít đồng nhất

**Cách 1 — DP hai chiều, `O(c × amount)` thời gian và bộ nhớ.** `dp[i][x]` dùng `i` loại xu đầu; cùng một loại xu có thể dùng nhiều lần.

```java
static int coinChange2D(int[] coins, int amount) {
    int n = coins.length, inf = amount + 1;
    int[][] dp = new int[n + 1][amount + 1];
    for (int i = 1; i <= n; i++) {
        Arrays.fill(dp[i], inf);
        dp[i][0] = 0;
        for (int x = 1; x <= amount; x++) {
            dp[i][x] = dp[i - 1][x];
            if (x >= coins[i - 1] && dp[i][x - coins[i - 1]] != inf)
                dp[i][x] = Math.min(dp[i][x], dp[i][x - coins[i - 1]] + 1);
        }
    }
    return dp[n][amount] == inf ? -1 : dp[n][amount];
}
```

**Cách 2 — DP một chiều, `O(c × amount)` thời gian, `O(amount)` bộ nhớ.** Duyệt tăng `x` để tái sử dụng cùng mệnh giá.

```java
static int coinChange1D(int[] coins, int amount) {
    int inf = amount + 1;
    int[] dp = new int[amount + 1];
    Arrays.fill(dp, inf); dp[0] = 0;
    for (int coin : coins)
        for (int x = coin; x <= amount; x++)
            dp[x] = Math.min(dp[x], dp[x - coin] + 1);
    return dp[amount] == inf ? -1 : dp[amount];
}
```

### 45. Chuỗi con đối xứng dài nhất

**Cách 1 — Kiểm tra mọi chuỗi con, `O(n³)` thời gian, `O(n)` bộ nhớ tạm.**

```java
static String longestPalindromeBrute(String s) {
    String best = "";
    for (int l = 0; l < s.length(); l++) for (int r = l; r < s.length(); r++) {
        if (r - l + 1 <= best.length()) continue;
        String part = s.substring(l, r + 1);
        if (part.contentEquals(new StringBuilder(part).reverse())) best = part;
    }
    return best;
}
```

**Cách 2 — Mở rộng quanh mỗi tâm, `O(n²)` thời gian, `O(1)` bộ nhớ phụ.** Có tâm lẻ và tâm chẵn.

```java
static String longestPalindromeExpand(String s) {
    int bestL = 0, bestLen = 0;
    for (int center = 0; center < s.length(); center++) {
        for (int type = 0; type < 2; type++) {
            int l = center, r = center + type;
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) { l--; r++; }
            int len = r - l - 1;
            if (len > bestLen) { bestLen = len; bestL = l + 1; }
        }
    }
    return s.substring(bestL, bestL + bestLen);
}
```

## Hard — 5 bài

### 46. Trung vị của hai mảng đã sắp xếp

**Cách 1 — Gộp mảng rồi lấy giữa, `O(m+n)` thời gian và bộ nhớ.**

```java
static double medianMerge(int[] a, int[] b) {
    int[] merged = new int[a.length + b.length];
    int i = 0, j = 0, k = 0;
    while (i < a.length && j < b.length) merged[k++] = a[i] <= b[j] ? a[i++] : b[j++];
    while (i < a.length) merged[k++] = a[i++];
    while (j < b.length) merged[k++] = b[j++];
    int n = merged.length;
    return n % 2 == 1 ? merged[n / 2] : ((long) merged[n / 2 - 1] + merged[n / 2]) / 2.0;
}
```

**Cách 2 — Tìm điểm chia nhị phân trên mảng ngắn hơn, `O(log(min(m,n)))` thời gian, `O(1)` bộ nhớ.**

```java
static double medianBinary(int[] a, int[] b) {
    if (a.length > b.length) return medianBinary(b, a);
    int m = a.length, n = b.length, half = (m + n + 1) / 2;
    int low = 0, high = m;
    while (low <= high) {
        int i = low + (high - low) / 2, j = half - i;
        int leftA = i == 0 ? Integer.MIN_VALUE : a[i - 1];
        int rightA = i == m ? Integer.MAX_VALUE : a[i];
        int leftB = j == 0 ? Integer.MIN_VALUE : b[j - 1];
        int rightB = j == n ? Integer.MAX_VALUE : b[j];
        if (leftA <= rightB && leftB <= rightA) {
            int leftMax = Math.max(leftA, leftB);
            if ((m + n) % 2 == 1) return leftMax;
            return (leftMax + (double) Math.min(rightA, rightB)) / 2.0;
        }
        if (leftA > rightB) high = i - 1;
        else low = i + 1;
    }
    throw new IllegalArgumentException("Hai mảng đầu vào không hợp lệ");
}
```

### 47. Tính lượng nước mưa có thể giữ

**Cách 1 — Tính tường cao nhất bên trái/phải cho từng cột, `O(n²)` thời gian, `O(1)` bộ nhớ.**

```java
static int trapBrute(int[] height) {
    int water = 0;
    for (int i = 0; i < height.length; i++) {
        int left = 0, right = 0;
        for (int l = 0; l <= i; l++) left = Math.max(left, height[l]);
        for (int r = i; r < height.length; r++) right = Math.max(right, height[r]);
        water += Math.min(left, right) - height[i];
    }
    return water;
}
```

**Cách 2 — Hai con trỏ giữ cực đại hai bên, `O(n)` thời gian, `O(1)` bộ nhớ.**

```java
static int trapTwoPointers(int[] height) {
    int left = 0, right = height.length - 1, leftMax = 0, rightMax = 0, water = 0;
    while (left < right) {
        if (height[left] <= height[right]) {
            leftMax = Math.max(leftMax, height[left]);
            water += leftMax - height[left++];
        } else {
            rightMax = Math.max(rightMax, height[right]);
            water += rightMax - height[right--];
        }
    }
    return water;
}
```

### 48. Biến đổi từ này thành từ khác

**Cách 1 — Dựng đồ thị bằng cách so sánh mọi cặp từ rồi BFS, `O(N²L)` thời gian, `O(N²)` bộ nhớ.**

```java
static int ladderLengthBrute(String begin, String end, List<String> wordList) {
    if (begin.equals(end)) return 1;
    Set<String> unique = new HashSet<>(wordList);
    if (!unique.contains(end)) return 0;
    List<String> words = new ArrayList<>(unique);
    if (!unique.contains(begin)) words.add(begin);
    int n = words.size(), start = words.indexOf(begin), target = words.indexOf(end);
    List<List<Integer>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
    for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) {
        int diff = 0;
        for (int c = 0; c < begin.length() && diff <= 1; c++)
            if (words.get(i).charAt(c) != words.get(j).charAt(c)) diff++;
        if (diff == 1) { graph.get(i).add(j); graph.get(j).add(i); }
    }
    int[] dist = new int[n]; Arrays.fill(dist, -1);
    Queue<Integer> q = new ArrayDeque<>(); q.offer(start); dist[start] = 1;
    while (!q.isEmpty()) {
        int u = q.poll();
        if (u == target) return dist[u];
        for (int v : graph.get(u)) if (dist[v] == -1) { dist[v] = dist[u] + 1; q.offer(v); }
    }
    return 0;
}
```

**Cách 2 — BFS qua mẫu ký tự đại diện, thường `O(NL²)` do tạo khóa chuỗi, `O(NL)` bộ nhớ.** Mỗi mẫu chỉ cần mở rộng một lần.

```java
static int ladderLengthPatterns(String begin, String end, List<String> wordList) {
    if (begin.equals(end)) return 1;
    Set<String> words = new HashSet<>(wordList);
    if (!words.contains(end)) return 0;
    words.add(begin);
    Map<String, List<String>> patterns = new HashMap<>();
    for (String word : words) for (int i = 0; i < word.length(); i++) {
        String key = word.substring(0, i) + '*' + word.substring(i + 1);
        patterns.computeIfAbsent(key, x -> new ArrayList<>()).add(word);
    }
    Queue<String> q = new ArrayDeque<>(); q.offer(begin);
    Map<String, Integer> dist = new HashMap<>(); dist.put(begin, 1);
    Set<String> expanded = new HashSet<>();
    while (!q.isEmpty()) {
        String word = q.poll();
        for (int i = 0; i < word.length(); i++) {
            String key = word.substring(0, i) + '*' + word.substring(i + 1);
            if (!expanded.add(key)) continue;
            for (String next : patterns.getOrDefault(key, Collections.emptyList())) {
                if (dist.containsKey(next)) continue;
                int steps = dist.get(word) + 1;
                if (next.equals(end)) return steps;
                dist.put(next, steps); q.offer(next);
            }
        }
    }
    return 0;
}
```

### 49. Bài toán N quân hậu

**Cách 1 — Quay lui và kiểm tra từng cột/đường chéo, tốn khoảng `O(n!)` nhánh trong trường hợp xấu.**

```java
static List<List<String>> solveNQueensBasic(int n) {
    List<List<String>> out = new ArrayList<>();
    int[] colAtRow = new int[n];
    boolean[] cols = new boolean[n], diag1 = new boolean[2 * n - 1], diag2 = new boolean[2 * n - 1];
    queensDfs(0, n, colAtRow, cols, diag1, diag2, out);
    return out;
}

static void queensDfs(int row, int n, int[] colAtRow, boolean[] cols,
                      boolean[] diag1, boolean[] diag2, List<List<String>> out) {
    if (row == n) {
        List<String> board = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            char[] line = new char[n]; Arrays.fill(line, '.'); line[colAtRow[r]] = 'Q';
            board.add(new String(line));
        }
        out.add(board); return;
    }
    for (int c = 0; c < n; c++) {
        int d1 = row - c + n - 1, d2 = row + c;
        if (cols[c] || diag1[d1] || diag2[d2]) continue;
        colAtRow[row] = c; cols[c] = diag1[d1] = diag2[d2] = true;
        queensDfs(row + 1, n, colAtRow, cols, diag1, diag2, out);
        cols[c] = diag1[d1] = diag2[d2] = false;
    }
}
```

**Cách 2 — Bitmask cho cột và đường chéo, vẫn có giới hạn tổ hợp nhưng kiểm tra nhánh bằng phép bit `O(1)`.**

```java
static List<List<String>> solveNQueensBits(int n) {
    List<List<String>> out = new ArrayList<>();
    queensBitsDfs(0, n, 0, 0, 0, new ArrayList<>(), out);
    return out;
}

static void queensBitsDfs(int row, int n, int cols, int diagLeft, int diagRight,
                          List<String> board, List<List<String>> out) {
    if (row == n) { out.add(new ArrayList<>(board)); return; }
    int full = (1 << n) - 1;
    int available = full & ~(cols | diagLeft | diagRight);
    while (available != 0) {
        int bit = available & -available;
        available -= bit;
        int col = Integer.numberOfTrailingZeros(bit);
        char[] line = new char[n]; Arrays.fill(line, '.'); line[col] = 'Q';
        board.add(new String(line));
        queensBitsDfs(row + 1, n, cols | bit, ((diagLeft | bit) << 1) & full,
                      (diagRight | bit) >>> 1, board, out);
        board.remove(board.size() - 1);
    }
}
```

### 50. Chuỗi con nhỏ nhất chứa đủ ký tự

**Cách 1 — Thử từng điểm bắt đầu và mở rộng đến khi đủ ký tự, `O(n² × A)` thời gian, `O(A)` bộ nhớ.** `A=128` với đầu vào ASCII.

```java
static boolean coversWindow(int[] have, int[] need) {
    for (int i = 0; i < 128; i++) if (have[i] < need[i]) return false;
    return true;
}

static String minWindowBrute(String s, String t) {
    int[] need = new int[128];
    for (char c : t.toCharArray()) need[c]++;
    int bestStart = -1, bestLen = Integer.MAX_VALUE;
    for (int left = 0; left < s.length(); left++) {
        int[] have = new int[128];
        for (int right = left; right < s.length(); right++) {
            have[s.charAt(right)]++;
            if (coversWindow(have, need)) {
                if (right - left + 1 < bestLen) { bestStart = left; bestLen = right - left + 1; }
                break;
            }
        }
    }
    return bestStart == -1 ? "" : s.substring(bestStart, bestStart + bestLen);
}
```

**Cách 2 — Cửa sổ trượt, `O(n + |t| + A)` thời gian, `O(A)` bộ nhớ.** Mở rộng phải cho đủ ký tự rồi thu trái hết mức có thể.

```java
static String minWindowSliding(String s, String t) {
    int[] need = new int[128], have = new int[128];
    int required = 0;
    for (char c : t.toCharArray()) { if (need[c]++ == 0) required++; }
    int formed = 0, left = 0, bestStart = 0, bestLen = Integer.MAX_VALUE;
    for (int right = 0; right < s.length(); right++) {
        char c = s.charAt(right);
        have[c]++;
        if (need[c] > 0 && have[c] == need[c]) formed++;
        while (formed == required) {
            if (right - left + 1 < bestLen) { bestStart = left; bestLen = right - left + 1; }
            char drop = s.charAt(left++);
            if (need[drop] > 0 && have[drop] == need[drop]) formed--;
            have[drop]--;
        }
    }
    return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
}
```
