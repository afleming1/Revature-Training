package com.revature;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({TestLevel1.class, TestLevel2.class, TestLevel3.class, TestLevel4.class, TestLevel5.class})
public class TestSuite {}
