package programs;
import com.battle.heroes.army.*;
import com.battle.heroes.army.programs.GeneratePreset;
import java.util.*;
public class GeneratePresetImpl implements GeneratePreset {
 public Army generate(List<Unit> unitList, int maxPoints) {
  List<Unit> types = new ArrayList<>(unitList);
  types.removeIf(u -> u.getCost() <= 0);
  types.sort(Comparator.comparingDouble((Unit u)->(double)u.getBaseAttack()/u.getCost()).thenComparingDouble(u->(double)u.getHealth()/u.getCost()).reversed());
  List<Unit> units = new ArrayList<>();
  Map<String,Integer> counts = new HashMap<>();
  int points=0;
  for(Unit u:types) {
   int count=counts.getOrDefault(u.getUnitType(),0);
   while(count<11 && u.getCost()<=maxPoints-points && units.size()<63) {
    int i=units.size();
    units.add(new Unit(u.getUnitType()+" "+(count+1),u.getUnitType(),u.getHealth(),u.getBaseAttack(),u.getCost(),u.getAttackType(),u.getAttackBonuses(),u.getDefenceBonuses(),i/21,i%21));
    points+=u.getCost(); count++;
   }
   counts.put(u.getUnitType(),count);
  }
  Army army=new Army(units); army.setPoints(points); return army;
 }
}
