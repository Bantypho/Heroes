package programs;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;
import java.util.*;
public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {
 public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
  Map<Integer,Unit> front=new LinkedHashMap<>();
  for(List<Unit> row:unitsByRow) for(Unit u:row) {
   if(u==null || !u.isAlive()) continue;
   Unit old=front.get(u.getyCoordinate());
   if(old==null || (isLeftArmyTarget ? u.getxCoordinate()>old.getxCoordinate() : u.getxCoordinate()<old.getxCoordinate())) front.put(u.getyCoordinate(),u);
  }
  return new ArrayList<>(front.values());
 }
}
