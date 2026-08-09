class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val groups = HashMap<String, MutableList<String>>()
        for ( i in strs){
            val ch = i.toCharArray().sortedArray().joinToString("")

            groups.getOrPut(ch){ mutableListOf() }.add(i)

        }
        
        return groups.values.toList()
    }
}
