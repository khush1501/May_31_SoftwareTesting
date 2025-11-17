package hooks;

import com.google.common.collect.Ordering;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;

public class Hooks {

	@Before(order = 1)
	public void clearCache1() {

		System.out.println("clearCache1 from browser ");
	}

	@Before(order = 2)
	public void clearCache2() {

		System.out.println("clearCache2 from browser ");
	}

	@After(order = 1)
	public void clearHistory1() {

		System.out.println("clearHistory1 from browser ");
	}

	@After(order = 2)
	public void clearHistory2() {

		System.out.println("clearHistory2 from browser ");
	}

	@BeforeStep
	public void beforeStep() {

		System.out.println("before step running");
	}

	@AfterStep
	public void afterStep() {
		System.out.println("After step running");
	}
}
