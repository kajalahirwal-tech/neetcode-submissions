class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        val sSorted = s.toCharArray().sortedArray()
        val tSorted = t.toCharArray().sortedArray()
        return sSorted.contentEquals(tSorted)
    }
}
