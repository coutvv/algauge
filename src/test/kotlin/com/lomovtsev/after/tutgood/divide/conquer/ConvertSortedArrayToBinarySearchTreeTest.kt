package com.lomovtsev.after.tutgood.divide.conquer

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ConvertSortedArrayToBinarySearchTreeTest {

    val alg = ConvertSortedArrayToBinarySearchTree()

    @Test
    fun testSimple() {
        val result = alg.sortedArrayToBST(intArrayOf(-10, -3, 0, 5, 9))
        val expected1 = TreeNode(
            0,
            TreeNode(
                `val` = -3,
                left = TreeNode(-10)

            ),
            TreeNode(
                9, left = TreeNode(5)
            )
        )
        val expected2 = TreeNode(
            0,
            TreeNode(
                `val` = -10,
                right = TreeNode(-3)

            ),
            TreeNode(
                5, right = TreeNode(9)
            )
        )
        
        assertTrue(result == expected1 || result == expected2)
        
    }
    
    @Test
    fun testSecond() {
        val result = alg.sortedArrayToBST(intArrayOf(1, 3))
        
        assertEquals(TreeNode(1, right = TreeNode(3)), result)
        
    }
    
    @Test
    fun testMine() {
        val result = alg.sortedArrayToBST(intArrayOf(1,2,3))
        assertEquals(TreeNode(2, left = TreeNode(1), right = TreeNode(3)), result)
    }
}
