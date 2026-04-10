package chickenfarm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
public class GameController {
    @Autowired
    private Game game;


    @GetMapping("/state")
    public GameState getState() {

        return new GameState(
                game.getChickenCount(),
                game.getMoney(),
                game.getEggCount(),
                game.getUpgradeInfo(),
                game.isAutoSellEnabled()
        );
    }

    @PostMapping("/sell")
    public void sellEggs() {
        game.sellEggs();
    }


    @PostMapping("/tick")
    public void tick() {

        game.tick();
    }

    @PostMapping("/buy")
    public void buyChicken() {
        game.buyChicken();
    }

    @PostMapping("/upgrade")
    public void upgrade(@RequestBody Map<String, String> body) {
        String type = body.get("type");
        game.buyUpgrade(type);
    }

    @PostMapping("/toggleAutoSell")
    public void toggleAutoSell() {
        game.toggleAutoSell();
    }
}
