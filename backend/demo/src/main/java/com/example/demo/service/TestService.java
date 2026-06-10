@Service
public class TestService {

public List<Restaurant> getRestaurants() {
   List<Restaurant> restaurants = new ArrayList<>();
   restaurants.add(new Restaurant("Pizza Roma", "Paris", "Italian", 4.5));
   restaurants.add(new Restaurant("Sushi Time", "Lyon", "Japanese", 4.7));
   return restaurants;
}

}