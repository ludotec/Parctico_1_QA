package com.alkemy;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class ArchivoCSVTest extends TestCase {
    public ArchivoCSVTest(String testName) { super( testName ); }
    public static Test suite()
    {
        return new TestSuite( ArchivoCSVTest.class );
    }
    public void testApp()
    {
        assertTrue( true );
    }

}
