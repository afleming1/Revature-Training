package com.revature.junit;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({BuildingTests.class, TestHooks.class, ParameterizingTests.class, TestBasics.class})
public class TestSuite {}