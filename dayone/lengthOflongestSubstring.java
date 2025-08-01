package dayone;
/*
* 用哈希表（HashMap）记录每个字符最后一次出现的位置，这样可以快速判断字符是否重复以及获取上次出现的位置
* 定义两个指针，右指针遍历整个字符串，左指针标记当前窗口的起始位置（左边界）
* 当右指针遇到的字符已在哈希表中存在时，说明出现重复，需要将左指针移动到 "该字符上次出现位置 + 1" 和 "当前左指针" 中的较大值，确保窗口内无重复
* 每次移动右指针时，都计算当前窗口长度（右指针 - 左指针），并更新最大长度
* 具体实现上，我初始化左指针为 - 1（表示初始窗口左边界在字符串之外），遍历过程中不断更新哈希表中字符的位置，并动态调整左指针。对于空字符串直接返回 0，其他情况通过一次遍历即可完成计算。
* 时间复杂度是 O (n)，其中 n 是字符串长度，因为每个字符最多被访问一次；
* 空间复杂度是 O (k)，k 是字符串中不重复字符的数量，在最坏情况下（所有字符都不重复）为 O (n)。
 */
import java.util.*;
public class lengthOflongestSubstring {
    public static void main(String[] args) {
        String s = "bbbbb";
        int res = lengthOflongestSubstringSolution(s);
        System.out.println(res);
    }

    public static int lengthOflongestSubstringSolution(String s) {
        int left = -1;
        int maxLen = 0;
        int len = s.length();
        if (len == 0) {
            return 0;
        }

        Map<Character, Integer> map = new HashMap<>();
        for (int right = 0; right < len; right++) {
            char ch = s.charAt(right);
            
            if (map.containsKey(ch)) {
                left = Math.max(left, map.get(ch));
            }

            map.put(ch, right);
            maxLen = Math.max(maxLen, right - left);
        }

        return maxLen;
    }
}
