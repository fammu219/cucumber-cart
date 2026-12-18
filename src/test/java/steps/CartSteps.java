package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import shop.Cart;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @Given("an empty cart")
    public void anEmptyCart() {
        world.cart = new Cart();
        world.error = null;
    }

    @Given("the cart has {int} {string}")
    public void theCartHas(int quantity, String item) {
        world.cart.add(item, quantity);
    }

    @When("I add {int} {string} to the cart")
    public void iAdd(int quantity, String item) {
        try {
            world.cart.add(item, quantity);
        } catch (IllegalArgumentException e) {
            world.error = e;
        }
    }

    @When("the customer adds these items")
    public void theCustomerAddsTheseItems(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        try {
            for (Map<String, String> row : rows) {
                world.cart.add(row.get("item"), Integer.parseInt(row.get("quantity")));
            }
        } catch (IllegalArgumentException e) {
            world.error = e;
        }
    }

    @When("I remove {string} from the cart")
    public void iRemove(String item) {
        world.cart.remove(item);
    }

    @When("the customer applies the code {string}")
    public void theCustomerAppliesTheCode(String code) {
        try {
            world.cart.applyDiscountCode(code);
        } catch (IllegalArgumentException e) {
            world.error = e;
        }
    }

    @Then("the cart contains {int} {string}")
    public void theCartContains(int quantity, String item) {
        assertEquals(quantity, world.cart.getQuantity(item));
    }

    @Then("the cart does not contain {string}")
    public void theCartDoesNotContain(String item) {
        assertFalse(world.cart.contains(item));
    }

    @Then("the cart is empty")
    public void theCartIsEmpty() {
        assertTrue(world.cart.isEmpty());
    }

    @Then("the subtotal should be {money}")
    public void theSubtotalShouldBe(double expected) {
        assertEquals(expected, world.cart.subtotal(), 0.001);
    }

    @Then("the discounted subtotal should be {money}")
    public void theDiscountedSubtotalShouldBe(double expected) {
        assertEquals(expected, world.cart.discountedSubtotal(), 0.001);
    }

    @Then("the shipping should be {money}")
    public void theShippingShouldBe(double expected) {
        assertEquals(expected, world.cart.shipping(), 0.001);
    }

    @Then("the total should be {money}")
    public void theTotalShouldBe(double expected) {
        assertEquals(expected, world.cart.total(), 0.001);
    }

    @Then("the request is refused with message {string}")
    public void theRequestIsRefused(String message) {
        assertNotNull(world.error, "Expected an error but none was thrown");
        assertEquals(message, world.error.getMessage());
    }
}