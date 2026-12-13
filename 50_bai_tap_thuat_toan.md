# 50 bài tập thuật toán Java

> Bộ bài tập dành cho người mới học Java, sắp xếp theo độ khó: **35 Easy (70%)**, **10 Medium (20%)**, **5 Hard (10%)**. Mỗi bài là một hàm độc lập; hãy tự tạo `class Solution` và viết hàm theo chữ ký gợi ý. Mảng dùng chỉ số bắt đầu từ `0`.

## Easy — 35 bài

### 1. Two Sum
**Chủ đề:** Mảng, HashMap · **Hàm:** `int[] twoSum(int[] nums, int target)`

Cho mảng số nguyên `nums` và số `target`. Trả về chỉ số của hai phần tử khác nhau có tổng bằng `target`. Đảm bảo có đúng một đáp án.

**Ví dụ:** `nums = [2,7,11,15], target = 9` → `[0,1]`  
**Giới hạn:** `2 ≤ nums.length ≤ 10^4`.

### 2. Đảo ngược chuỗi ký tự
**Chủ đề:** Mảng, hai con trỏ · **Hàm:** `void reverseString(char[] s)`

Đảo ngược các ký tự ngay trên mảng `s`, không tạo mảng ký tự khác.

**Ví dụ:** `['h','e','l','l','o']` → `['o','l','l','e','h']`  
**Giới hạn:** `1 ≤ s.length ≤ 10^5`.

### 3. Kiểm tra chuỗi đối xứng
**Chủ đề:** Chuỗi, hai con trỏ · **Hàm:** `boolean isPalindrome(String s)`

Trả về `true` nếu chuỗi đọc xuôi và ngược giống nhau. Bỏ qua khoảng trắng, dấu câu và không phân biệt chữ hoa/chữ thường. Chỉ xét ký tự chữ và số.

**Ví dụ:** `"A man, a plan, a canal: Panama"` → `true`  
**Giới hạn:** `1 ≤ s.length ≤ 2 × 10^5`.

### 4. FizzBuzz
**Chủ đề:** Vòng lặp, điều kiện · **Hàm:** `List<String> fizzBuzz(int n)`

Trả về danh sách từ `1` đến `n`. Với bội số của 3 ghi `"Fizz"`, bội số của 5 ghi `"Buzz"`, bội số của cả hai ghi `"FizzBuzz"`; các số khác ghi dạng chuỗi của số đó.

**Ví dụ:** `n = 5` → `["1","2","Fizz","4","Buzz"]`  
**Giới hạn:** `1 ≤ n ≤ 10^4`.

### 5. Tìm giá trị lớn nhất
**Chủ đề:** Mảng, duyệt tuyến tính · **Hàm:** `int findMax(int[] nums)`

Trả về phần tử lớn nhất trong mảng số nguyên.

**Ví dụ:** `nums = [-4, 7, 2, 7]` → `7`  
**Giới hạn:** `1 ≤ nums.length ≤ 10^5`.

### 6. Tìm cả nhỏ nhất và lớn nhất
**Chủ đề:** Mảng, duyệt tuyến tính · **Hàm:** `int[] findMinMax(int[] nums)`

Trả về mảng hai phần tử `[giá trị nhỏ nhất, giá trị lớn nhất]`.

**Ví dụ:** `nums = [5, -2, 8, 1]` → `[-2, 8]`  
**Giới hạn:** `1 ≤ nums.length ≤ 10^5`.

### 7. Đếm số lần xuất hiện
**Chủ đề:** Mảng, đếm · **Hàm:** `int countOccurrences(int[] nums, int target)`

Đếm có bao nhiêu phần tử trong `nums` bằng `target`.

**Ví dụ:** `nums = [1,2,2,3,2], target = 2` → `3`  
**Giới hạn:** `0 ≤ nums.length ≤ 10^5`.

### 8. Xóa phần tử trùng trong mảng đã sắp xếp
**Chủ đề:** Mảng, hai con trỏ · **Hàm:** `int removeDuplicates(int[] nums)`

Mảng `nums` được sắp xếp không giảm. Xóa phần tử trùng ngay trên mảng và trả về số phần tử khác nhau `k`. Sau khi chạy, `k` phần tử đầu tiên của mảng phải là các giá trị duy nhất theo đúng thứ tự.

**Ví dụ:** `nums = [1,1,2]` → trả `2`, phần đầu thành `[1,2,...]`  
**Giới hạn:** `1 ≤ nums.length ≤ 3 × 10^4`.

### 9. Dồn số 0 về cuối
**Chủ đề:** Mảng, hai con trỏ · **Hàm:** `void moveZeroes(int[] nums)`

Dồn mọi số `0` về cuối mảng, giữ nguyên thứ tự tương đối của các số khác `0`. Thực hiện ngay trên mảng.

**Ví dụ:** `[0,1,0,3,12]` → `[1,3,12,0,0]`  
**Giới hạn:** `1 ≤ nums.length ≤ 10^4`.

### 10. Gộp hai mảng đã sắp xếp
**Chủ đề:** Mảng, hai con trỏ · **Hàm:** `int[] mergeSortedArrays(int[] a, int[] b)`

Cho hai mảng số nguyên đã sắp xếp không giảm. Trả về mảng mới chứa tất cả phần tử theo thứ tự không giảm.

**Ví dụ:** `a = [1,3,5], b = [2,4,6]` → `[1,2,3,4,5,6]`  
**Giới hạn:** `0 ≤ a.length, b.length ≤ 10^4`.

### 11. Tìm kiếm nhị phân
**Chủ đề:** Mảng, tìm kiếm nhị phân · **Hàm:** `int binarySearch(int[] nums, int target)`

Mảng `nums` đã sắp xếp tăng dần. Trả về chỉ số của `target`, hoặc `-1` nếu không tìm thấy.

**Ví dụ:** `nums = [-1,0,3,5,9,12], target = 9` → `4`  
**Giới hạn:** `0 ≤ nums.length ≤ 10^4`.

### 12. Ký tự đầu tiên không lặp
**Chủ đề:** Chuỗi, đếm · **Hàm:** `int firstUniqChar(String s)`

Trả về chỉ số của ký tự đầu tiên chỉ xuất hiện một lần. Nếu không có, trả về `-1`. Chuỗi chỉ gồm chữ cái tiếng Anh thường.

**Ví dụ:** `s = "leetcode"` → `0`  
**Giới hạn:** `1 ≤ s.length ≤ 10^5`.

### 13. Chuỗi ngoặc hợp lệ
**Chủ đề:** Chuỗi, Stack · **Hàm:** `boolean isValid(String s)`

Chuỗi chỉ gồm `()[]{}`. Kiểm tra các dấu ngoặc có được đóng đúng loại và đúng thứ tự hay không.

**Ví dụ:** `s = "{[()]}"` → `true`; `s = "(]"` → `false`  
**Giới hạn:** `1 ≤ s.length ≤ 10^4`.

### 14. Kiểm tra hai chuỗi là hoán vị ký tự
**Chủ đề:** Chuỗi, đếm · **Hàm:** `boolean isAnagram(String s, String t)`

Trả về `true` nếu `t` chứa đúng các ký tự của `s` với cùng số lần xuất hiện. Hai chuỗi chỉ gồm chữ cái tiếng Anh thường.

**Ví dụ:** `s = "anagram", t = "nagaram"` → `true`  
**Giới hạn:** `0 ≤ s.length, t.length ≤ 5 × 10^4`.

### 15. Đảo thứ tự các từ
**Chủ đề:** Chuỗi · **Hàm:** `String reverseWords(String s)`

Đảo thứ tự các từ trong chuỗi. Chuỗi kết quả chỉ có một dấu cách giữa hai từ và không có khoảng trắng ở đầu hoặc cuối.

**Ví dụ:** `s = "  hoc   Java vui  "` → `"vui Java hoc"`  
**Giới hạn:** `1 ≤ s.length ≤ 10^4`.

### 16. Tiền tố chung dài nhất
**Chủ đề:** Chuỗi · **Hàm:** `String longestCommonPrefix(String[] strs)`

Tìm tiền tố chung dài nhất của tất cả chuỗi. Nếu không có tiền tố chung, trả về chuỗi rỗng.

**Ví dụ:** `["flower","flow","flight"]` → `"fl"`  
**Giới hạn:** `1 ≤ strs.length ≤ 200`; mỗi chuỗi dài tối đa `200`.

### 17. Chuyển số La Mã thành số nguyên
**Chủ đề:** Chuỗi, điều kiện · **Hàm:** `int romanToInt(String s)`

Chuyển chuỗi La Mã hợp lệ gồm `I, V, X, L, C, D, M` thành số nguyên.

**Ví dụ:** `s = "MCMXCIV"` → `1994`  
**Giới hạn:** `1 ≤ s.length ≤ 15`; giá trị nằm trong `[1,3999]`.

### 18. Cộng một vào số dạng mảng
**Chủ đề:** Mảng, xử lý chữ số · **Hàm:** `int[] plusOne(int[] digits)`

Mảng `digits` biểu diễn một số nguyên không âm, mỗi phần tử là một chữ số. Cộng `1` và trả về mảng chữ số mới.

**Ví dụ:** `[1,2,9]` → `[1,3,0]`; `[9,9]` → `[1,0,0]`  
**Giới hạn:** `1 ≤ digits.length ≤ 100`.

### 19. Tìm số bị thiếu
**Chủ đề:** Mảng, tổng hoặc XOR · **Hàm:** `int missingNumber(int[] nums)`

Mảng có `n` số khác nhau trong khoảng `[0,n]`. Trả về số còn thiếu.

**Ví dụ:** `nums = [3,0,1]` → `2`  
**Giới hạn:** `1 ≤ nums.length ≤ 10^4`.

### 20. Kiểm tra có phần tử trùng
**Chủ đề:** Mảng, HashSet · **Hàm:** `boolean containsDuplicate(int[] nums)`

Trả về `true` nếu có ít nhất một giá trị xuất hiện từ hai lần trở lên.

**Ví dụ:** `[1,2,3,1]` → `true`  
**Giới hạn:** `1 ≤ nums.length ≤ 10^5`.

### 21. Giao của hai mảng
**Chủ đề:** Mảng, HashSet · **Hàm:** `int[] intersection(int[] a, int[] b)`

Trả về các giá trị xuất hiện trong cả hai mảng, mỗi giá trị chỉ lấy một lần. Thứ tự kết quả tùy ý.

**Ví dụ:** `a = [1,2,2,1], b = [2,2]` → `[2]`  
**Giới hạn:** `0 ≤ a.length, b.length ≤ 1000`.

### 22. Xoay mảng sang phải
**Chủ đề:** Mảng · **Hàm:** `void rotate(int[] nums, int k)`

Xoay mảng sang phải `k` bước, ngay trên mảng. `k` có thể lớn hơn độ dài mảng.

**Ví dụ:** `nums = [1,2,3,4,5,6,7], k = 3` → `[5,6,7,1,2,3,4]`  
**Giới hạn:** `1 ≤ nums.length ≤ 10^5`; `0 ≤ k ≤ 10^5`.

### 23. Tổng lớn nhất của đoạn con liên tiếp
**Chủ đề:** Mảng, quy hoạch động · **Hàm:** `int maxSubArray(int[] nums)`

Tìm tổng lớn nhất của một đoạn con liên tiếp không rỗng.

**Ví dụ:** `[-2,1,-3,4,-1,2,1,-5,4]` → `6` (đoạn `[4,-1,2,1]`)  
**Giới hạn:** `1 ≤ nums.length ≤ 10^5`.

### 24. Leo cầu thang
**Chủ đề:** Quy hoạch động · **Hàm:** `int climbStairs(int n)`

Có thể leo `1` hoặc `2` bậc mỗi bước. Tính số cách khác nhau để lên bậc thứ `n`.

**Ví dụ:** `n = 4` → `5`  
**Giới hạn:** `1 ≤ n ≤ 45`.

### 25. Số Fibonacci thứ n
**Chủ đề:** Vòng lặp, quy hoạch động · **Hàm:** `int fib(int n)`

Tính `F(n)`, với `F(0)=0`, `F(1)=1` và `F(n)=F(n-1)+F(n-2)`.

**Ví dụ:** `n = 6` → `8`  
**Giới hạn:** `0 ≤ n ≤ 30`.

### 26. Tính giai thừa
**Chủ đề:** Vòng lặp, đệ quy · **Hàm:** `long factorial(int n)`

Tính `n! = 1 × 2 × ... × n`, quy ước `0! = 1`.

**Ví dụ:** `n = 5` → `120`  
**Giới hạn:** `0 ≤ n ≤ 20`.

### 27. Ước chung lớn nhất
**Chủ đề:** Toán, vòng lặp · **Hàm:** `int gcd(int a, int b)`

Trả về ước chung lớn nhất của hai số nguyên không âm, dùng thuật toán Euclid.

**Ví dụ:** `a = 48, b = 18` → `6`  
**Giới hạn:** `0 ≤ a,b ≤ 10^9`; ít nhất một số khác `0`.

### 28. Kiểm tra số nguyên tố
**Chủ đề:** Toán, vòng lặp · **Hàm:** `boolean isPrime(int n)`

Trả về `true` nếu `n` là số nguyên tố.

**Ví dụ:** `n = 29` → `true`; `n = 1` → `false`  
**Giới hạn:** `0 ≤ n ≤ 10^9`.

### 29. Kiểm tra lũy thừa của hai
**Chủ đề:** Bit, số nguyên · **Hàm:** `boolean isPowerOfTwo(int n)`

Trả về `true` nếu tồn tại số nguyên không âm `k` sao cho `n = 2^k`.

**Ví dụ:** `n = 16` → `true`; `n = 18` → `false`  
**Giới hạn:** `-2^31 ≤ n ≤ 2^31 - 1`.

### 30. Căn bậc hai nguyên
**Chủ đề:** Tìm kiếm nhị phân · **Hàm:** `int mySqrt(int x)`

Trả về phần nguyên của căn bậc hai không âm của `x` (làm tròn xuống). Không dùng hàm căn bậc hai có sẵn.

**Ví dụ:** `x = 8` → `2`  
**Giới hạn:** `0 ≤ x ≤ 2^31 - 1`.

### 31. Đếm nguyên âm
**Chủ đề:** Chuỗi, duyệt · **Hàm:** `int countVowels(String s)`

Đếm số ký tự nguyên âm `a, e, i, o, u` trong chuỗi, không phân biệt hoa thường.

**Ví dụ:** `s = "Hello Java"` → `4`  
**Giới hạn:** `0 ≤ s.length ≤ 10^5`.

### 32. Đếm tần suất ký tự
**Chủ đề:** Chuỗi, HashMap · **Hàm:** `Map<Character, Integer> charFrequency(String s)`

Trả về số lần xuất hiện của mỗi ký tự trong chuỗi. Không tính khoảng trắng; phân biệt chữ hoa và chữ thường.

**Ví dụ:** `s = "aba"` → `{a=2, b=1}`  
**Giới hạn:** `0 ≤ s.length ≤ 10^5`.

### 33. Ghép hai chuỗi xen kẽ
**Chủ đề:** Chuỗi, hai con trỏ · **Hàm:** `String mergeAlternately(String word1, String word2)`

Ghép từng ký tự của hai chuỗi xen kẽ, bắt đầu từ `word1`. Nếu một chuỗi dài hơn, nối phần còn lại vào cuối.

**Ví dụ:** `word1 = "abc", word2 = "pqrs"` → `"apbqcrs"`  
**Giới hạn:** `1 ≤ word1.length, word2.length ≤ 100`.

### 34. Xóa một giá trị khỏi mảng
**Chủ đề:** Mảng, hai con trỏ · **Hàm:** `int removeElement(int[] nums, int val)`

Xóa mọi lần xuất hiện của `val` ngay trên mảng. Trả về số phần tử còn lại `k`; `k` phần tử đầu tiên phải không bằng `val`.

**Ví dụ:** `nums = [3,2,2,3], val = 3` → trả `2`, phần đầu thành `[2,2,...]`  
**Giới hạn:** `0 ≤ nums.length ≤ 100`.

### 35. Tìm phần tử xuất hiện một lần
**Chủ đề:** Mảng, XOR · **Hàm:** `int singleNumber(int[] nums)`

Mỗi số xuất hiện đúng hai lần, ngoại trừ một số xuất hiện một lần. Tìm số đó với bộ nhớ phụ `O(1)`.

**Ví dụ:** `nums = [4,1,2,1,2]` → `4`  
**Giới hạn:** `1 ≤ nums.length ≤ 3 × 10^4`.

## Medium — 10 bài

### 36. Top K phần tử xuất hiện nhiều nhất
**Chủ đề:** HashMap, Heap · **Hàm:** `int[] topKFrequent(int[] nums, int k)`

Trả về `k` giá trị xuất hiện nhiều nhất. Đảm bảo đáp án là duy nhất; thứ tự kết quả tùy ý.

**Ví dụ:** `nums = [1,1,1,2,2,3], k = 2` → `[1,2]`  
**Giới hạn:** `1 ≤ nums.length ≤ 10^5`; `1 ≤ k ≤ số giá trị khác nhau`.

### 37. Chuỗi con dài nhất không có ký tự lặp
**Chủ đề:** Chuỗi, cửa sổ trượt · **Hàm:** `int lengthOfLongestSubstring(String s)`

Tìm độ dài lớn nhất của một chuỗi con liên tiếp không chứa ký tự lặp.

**Ví dụ:** `s = "abcabcbb"` → `3` (chuỗi con `"abc"`)  
**Giới hạn:** `0 ≤ s.length ≤ 5 × 10^4`.

### 38. Tổng ba số bằng không
**Chủ đề:** Mảng, sắp xếp, hai con trỏ · **Hàm:** `List<List<Integer>> threeSum(int[] nums)`

Tìm mọi bộ ba chỉ số khác nhau sao cho tổng ba giá trị bằng `0`. Không trả về các bộ ba trùng nhau.

**Ví dụ:** `[-1,0,1,2,-1,-4]` → `[[-1,-1,2],[-1,0,1]]`  
**Giới hạn:** `3 ≤ nums.length ≤ 3000`.

### 39. Tích mảng ngoại trừ chính nó
**Chủ đề:** Mảng, tiền tố và hậu tố · **Hàm:** `int[] productExceptSelf(int[] nums)`

Trả về mảng `answer` sao cho `answer[i]` bằng tích mọi phần tử của `nums` ngoại trừ `nums[i]`. Không dùng phép chia.

**Ví dụ:** `[1,2,3,4]` → `[24,12,8,6]`  
**Giới hạn:** `2 ≤ nums.length ≤ 10^5`; tích kết quả nằm trong kiểu `int`.

### 40. Gom nhóm các từ đảo chữ
**Chủ đề:** Chuỗi, HashMap · **Hàm:** `List<List<String>> groupAnagrams(String[] strs)`

Gom các chuỗi là hoán vị ký tự của nhau vào cùng một nhóm. Thứ tự nhóm và phần tử trong nhóm tùy ý.

**Ví dụ:** `["eat","tea","tan","ate","nat","bat"]` → `[["eat","tea","ate"],["tan","nat"],["bat"]]`  
**Giới hạn:** `1 ≤ strs.length ≤ 10^4`; tổng độ dài chuỗi không quá `10^5`.

### 41. Tìm kiếm trong mảng xoay
**Chủ đề:** Mảng, tìm kiếm nhị phân · **Hàm:** `int search(int[] nums, int target)`

Mảng tăng dần bị xoay tại một điểm, không có phần tử trùng. Trả về chỉ số `target`, hoặc `-1` nếu không có.

**Ví dụ:** `nums = [4,5,6,7,0,1,2], target = 0` → `4`  
**Giới hạn:** `1 ≤ nums.length ≤ 5000`.

### 42. Nhiệt độ cao hơn gần nhất
**Chủ đề:** Mảng, Stack đơn điệu · **Hàm:** `int[] dailyTemperatures(int[] temperatures)`

Với mỗi ngày, tìm số ngày cần chờ đến một ngày có nhiệt độ cao hơn. Nếu không có ngày như vậy, ghi `0`.

**Ví dụ:** `[73,74,75,71,69,72,76,73]` → `[1,1,4,2,1,1,0,0]`  
**Giới hạn:** `1 ≤ temperatures.length ≤ 10^5`.

### 43. Đếm số đảo
**Chủ đề:** Đồ thị, BFS/DFS · **Hàm:** `int numIslands(char[][] grid)`

Lưới gồm `'1'` (đất) và `'0'` (nước). Đếm các đảo; đất nối với nhau theo chiều ngang hoặc dọc thuộc cùng một đảo.

**Ví dụ:** `[['1','1','0'],['0','1','0'],['1','0','1']]` → `3`  
**Giới hạn:** `1 ≤ số hàng, số cột ≤ 300`.

### 44. Đổi tiền ít đồng nhất
**Chủ đề:** Quy hoạch động · **Hàm:** `int coinChange(int[] coins, int amount)`

Cho các mệnh giá xu không giới hạn số lượng. Tìm số xu ít nhất để tạo đúng `amount`; trả `-1` nếu không thể.

**Ví dụ:** `coins = [1,2,5], amount = 11` → `3` (5+5+1)  
**Giới hạn:** `1 ≤ coins.length ≤ 12`; `0 ≤ amount ≤ 10^4`.

### 45. Chuỗi con đối xứng dài nhất
**Chủ đề:** Chuỗi, mở rộng từ tâm · **Hàm:** `String longestPalindrome(String s)`

Trả về một chuỗi con liên tiếp dài nhất đọc xuôi và ngược giống nhau. Nếu có nhiều đáp án, trả về đáp án bất kỳ.

**Ví dụ:** `s = "babad"` → `"bab"` hoặc `"aba"`  
**Giới hạn:** `1 ≤ s.length ≤ 1000`.

## Hard — 5 bài

### 46. Trung vị của hai mảng đã sắp xếp
**Chủ đề:** Mảng, tìm kiếm nhị phân · **Hàm:** `double findMedianSortedArrays(int[] nums1, int[] nums2)`

Tìm trung vị của hai mảng tăng dần. Hướng tới độ phức tạp thời gian `O(log(min(m,n)))`.

**Ví dụ:** `nums1 = [1,3], nums2 = [2]` → `2.0`  
**Giới hạn:** Tổng số phần tử từ `1` đến `2000`.

### 47. Tính lượng nước mưa có thể giữ
**Chủ đề:** Mảng, hai con trỏ · **Hàm:** `int trap(int[] height)`

Mỗi phần tử là chiều cao một cột rộng `1`. Tính tổng lượng nước có thể giữ lại sau mưa.

**Ví dụ:** `[0,1,0,2,1,0,1,3,2,1,2,1]` → `6`  
**Giới hạn:** `1 ≤ height.length ≤ 2 × 10^4`; `0 ≤ height[i] ≤ 10^5`.

### 48. Biến đổi từ này thành từ khác
**Chủ đề:** Đồ thị, BFS · **Hàm:** `int ladderLength(String beginWord, String endWord, List<String> wordList)`

Tìm số từ ít nhất trong chuỗi biến đổi từ `beginWord` đến `endWord`. Mỗi bước chỉ đổi đúng một ký tự và từ mới phải có trong `wordList`. Trả `0` nếu không thể đến đích.

**Ví dụ:** `beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]` → `5`  
**Giới hạn:** Mọi từ có cùng độ dài; `1 ≤ độ dài từ ≤ 10`; `1 ≤ wordList.size() ≤ 5000`.

### 49. Bài toán N quân hậu
**Chủ đề:** Quay lui · **Hàm:** `List<List<String>> solveNQueens(int n)`

Đặt `n` quân hậu trên bàn cờ `n × n` sao cho không quân nào ăn được quân nào. Trả về mọi cách sắp xếp hợp lệ; mỗi bàn cờ là danh sách `n` chuỗi gồm `'.'` và `'Q'`.

**Ví dụ:** `n = 4` → có `2` cách sắp xếp  
**Giới hạn:** `1 ≤ n ≤ 9`.

### 50. Chuỗi con nhỏ nhất chứa đủ ký tự
**Chủ đề:** Chuỗi, cửa sổ trượt, HashMap · **Hàm:** `String minWindow(String s, String t)`

Tìm chuỗi con liên tiếp ngắn nhất của `s` chứa mọi ký tự trong `t` với đúng số lần xuất hiện cần thiết. Trả về `""` nếu không có.

**Ví dụ:** `s = "ADOBECODEBANC", t = "ABC"` → `"BANC"`  
**Giới hạn:** `1 ≤ s.length, t.length ≤ 10^5`.
