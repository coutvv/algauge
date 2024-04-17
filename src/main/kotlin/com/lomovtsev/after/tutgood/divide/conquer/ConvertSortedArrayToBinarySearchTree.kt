package com.lomovtsev.after.tutgood.divide.conquer

class ConvertSortedArrayToBinarySearchTree {
    fun sortedArrayToBST(nums: IntArray): TreeNode? {
        if (nums.isEmpty()) {
            return null
        }
        if (nums.size == 1) {
            return TreeNode(nums[0])
        }
        val numList = nums.toList()
        val rootIndex = numList.size / 2
        val rootNode = treeNode(
            numList[rootIndex],
            sortedArrayToBST(numList.subList(0, rootIndex).toIntArray()),
            sortedArrayToBST(numList.subList(rootIndex + 1, numList.size).toIntArray())
        )
        return rootNode
    }
    
    private fun treeNode(value: Int, left: TreeNode? = null, right: TreeNode? = null): TreeNode {
        val result = TreeNode(value)
        result.left = left
        result.right = right
        return result
    }
}

class TreeNode(
    var `val`: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as TreeNode

        if (`val` != other.`val`) return false
        if (left != other.left) return false
        if (right != other.right) return false

        return true
    }

    override fun hashCode(): Int {
        var result = `val`
        result = 31 * result + (left?.hashCode() ?: 0)
        result = 31 * result + (right?.hashCode() ?: 0)
        return result
    }
}
