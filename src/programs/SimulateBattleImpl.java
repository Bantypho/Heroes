package programs;
import com.battle.heroes.army.*;
import com.battle.heroes.army.programs.*;
import java.util.*;
public class SimulateBattleImpl implements SimulateBattle {
 private PrintBattleLog printBattleLog;
 public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
  List<Unit> a=new ArrayList<>(playerArmy.getUnits()),b=new ArrayList<>(computerArmy.getUnits());
  Comparator<Unit> order=Comparator.comparingInt(Unit::getBaseAttack).reversed();
  a.sort(order); b.sort(order);
  while(true) {
   a.removeIf(u->!u.isAlive()); b.removeIf(u->!u.isAlive());
   if(a.isEmpty()||b.isEmpty()) return;
   long before=health(a)+health(b); int i=0,j=0;
   while(i<a.size()||j<b.size()) {
    while(i<a.size()&&!a.get(i).isAlive()) i++;
    while(j<b.size()&&!b.get(j).isAlive()) j++;
    if(i<a.size()) attack(a.get(i++));
    while(j<b.size()&&!b.get(j).isAlive()) j++;
    if(j<b.size()) attack(b.get(j++));
   }
   if(health(a)+health(b)==before) return;
  }
 }
 private void attack(Unit u) throws InterruptedException {
  if(!u.isAlive()||u.getProgram()==null) return;
  Unit target=u.getProgram().attack();
  if(printBattleLog!=null) printBattleLog.printBattleLog(u,target);
 }
 private long health(List<Unit> units){long sum=0; for(Unit u:units) if(u.isAlive()) sum+=u.getHealth(); return sum;}
}
