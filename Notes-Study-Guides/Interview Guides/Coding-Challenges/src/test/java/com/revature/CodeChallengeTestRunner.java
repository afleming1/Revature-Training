package com.revature;

import com.hackerrank.HackerRankTestRunner;
import com.leetcode.LeetCodeTestRunner;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({LeetCodeTestRunner.class, HackerRankTestRunner.class})
public class CodeChallengeTestRunner {
}
