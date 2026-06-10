@RestController
public class TestController {

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/api/restaurants")
    public List<Restaurant> getRestaurants() {
        return testService.getRestaurants();
    }
}