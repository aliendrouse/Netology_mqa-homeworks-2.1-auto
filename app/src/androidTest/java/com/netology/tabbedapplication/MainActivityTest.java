package com.netology.tabbedapplication;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isSelected;
import static androidx.test.espresso.matcher.ViewMatchers.withContentDescription;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import androidx.test.espresso.ViewInteraction;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@LargeTest
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> mActivityScenarioRule =
            new ActivityScenarioRule<>(MainActivity.class);

    String firstTab = "Tab 1";
    String secondTab = "Tab 2";
    String textOnSectionLabelFirst = "Page: 1";
    String textOnSectionLabelSecond = "Page: 2";

    @Test
    public void mainActivityTest() {

        ViewInteraction firstTabVew = onView(withContentDescription(firstTab));
        firstTabVew.check(matches(allOf(isDisplayed(), isSelected())));

        ViewInteraction secondTabView = onView(withContentDescription(secondTab));
        secondTabView.check(matches(isDisplayed()));

       onView(allOf(withId(R.id.section_label), isDisplayed()))
               .check(matches(withText(textOnSectionLabelFirst)));

        secondTabView.perform(click());
        secondTabView.check(matches(isSelected()));

        onView(allOf(withId(R.id.section_label), isDisplayed()))
                .check(matches(withText(textOnSectionLabelSecond)));

        firstTabVew.perform(click());
        firstTabVew.check(matches(isSelected()));

        onView(allOf(withId(R.id.section_label), isDisplayed()))
                .check(matches(withText(textOnSectionLabelFirst)));
    }
}