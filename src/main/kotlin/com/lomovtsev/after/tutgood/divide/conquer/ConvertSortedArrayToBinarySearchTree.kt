package com.lomovtsev.after.tutgood.divide.conquer

class ConvertSortedArrayToBinarySearchTree {
    fun sortedArrayToBST(nums: IntArray): TreeNode? {
        if (nums.isEmpty()) {
            return null
        }
        if (nums.size == 1) {
            return TreeNode(nums[0])
        }
        return divideAndConquer(nums, 0, nums.size - 1)
    }

    private fun divideAndConquer(array: IntArray, leftBorder: Int, rightBorder: Int): TreeNode? {
        if (rightBorder < leftBorder) {
            return null
        }
        if (leftBorder == rightBorder) {
            return treeNode(array[leftBorder])
        }

        val rootIndex = (rightBorder + leftBorder) / 2
        return treeNode(
            array[rootIndex],
            divideAndConquer(array, leftBorder, rootIndex - 1),
            divideAndConquer(array, rootIndex + 1, rightBorder)
        )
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
