package utils;

import com.aventstack.extentreports.Status;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;
import io.cucumber.core.gherkin.DataTableArgument;
import io.cucumber.core.gherkin.DocStringArgument;
import stepdefinitions.Hooks;

public class ExtentCucumberAdapter implements ConcurrentEventListener {

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestStepStarted.class, this::handleStepStarted);
        publisher.registerHandlerFor(TestStepFinished.class, this::handleStepFinished);
    }

    private void handleStepStarted(TestStepStarted event) {
        if (event.getTestStep() instanceof PickleStepTestStep) {
            PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();
            String stepText = step.getStep().getKeyword() + step.getStep().getText();
            Hooks.scenarioTest.get().log(Status.INFO, stepText);

            // ✅ For your Cucumber version
            StepArgument argument = step.getStep().getArgument();

            if (argument != null) {
                if (argument instanceof DataTableArgument) {
                    Hooks.scenarioTest.get().log(Status.INFO,
                            "DataTable:\n" + ((DataTableArgument) argument).toString());
                } else if (argument instanceof DocStringArgument) {
                    Hooks.scenarioTest.get().log(Status.INFO,
                            "DocString:\n" + ((DocStringArgument) argument).getContent());
                }
            }
        }
    }




    private void handleStepFinished(TestStepFinished event) {
        if (event.getTestStep() instanceof PickleStepTestStep) {
            if (event.getResult().getStatus().isOk()) {
                Hooks.scenarioTest.get().log(Status.PASS, "✅ Step Passed");
            } else {
                Hooks.scenarioTest.get().log(Status.FAIL, "❌ Step Failed: " +
                        (event.getResult().getError() != null
                                ? event.getResult().getError().getMessage()
                                : ""));
            }
        }
    }
}
