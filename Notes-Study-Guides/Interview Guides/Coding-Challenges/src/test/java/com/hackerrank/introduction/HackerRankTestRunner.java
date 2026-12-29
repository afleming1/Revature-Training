package com.hackerrank.introduction;

import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite(failIfNoTests = false)
@SelectPackages("com.hackerrank")
public class HackerRankTestRunner {
}
