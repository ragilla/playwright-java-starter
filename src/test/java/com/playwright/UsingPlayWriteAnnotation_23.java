package com.playwright;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.junit.Options;
import com.microsoft.playwright.junit.OptionsFactory;

public class UsingPlayWriteAnnotation_23 implements OptionsFactory {
    @Override
    public Options getOptions() {
        return new Options().setLaunchOptions(new BrowserType.LaunchOptions().setHeadless(false)).setTestIdAttribute("data-test");
    }
}
