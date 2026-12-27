package programs;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.*;
import java.util.*;
public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {
 private static final int W=27,H=21;
 public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
  int sx=attackUnit.getxCoordinate(),sy=attackUnit.getyCoordinate(),tx=targetUnit.getxCoordinate(),ty=targetUnit.getyCoordinate();
  if(!inside(sx,sy)||!inside(tx,ty)) return Collections.emptyList();
  boolean[][] blocked=new boolean[W][H];
  for(Unit u:existingUnitList) if(u.isAlive() && inside(u.getxCoordinate(),u.getyCoordinate())) blocked[u.getxCoordinate()][u.getyCoordinate()]=true;
  blocked[sx][sy]=false; blocked[tx][ty]=false;
  int[] prev=new int[W*H]; Arrays.fill(prev,-1);
  int start=sx*H+sy,end=tx*H+ty; prev[start]=start;
  Queue<Integer> q=new ArrayDeque<>(); q.add(start);
  while(!q.isEmpty()) {
   int p=q.remove(); if(p==end) break;
   for(int dx=-1;dx<=1;dx++) for(int dy=-1;dy<=1;dy++) {
    int x=p/H+dx,y=p%H+dy;
    if(!inside(x,y)||blocked[x][y]) continue;
    int next=x*H+y; if(prev[next]!=-1) continue;
    prev[next]=p; q.add(next);
   }
  }
  if(prev[end]==-1) return Collections.emptyList();
  List<Edge> path=new ArrayList<>();
  for(int p=end;;p=prev[p]) {path.add(new Edge(p/H,p%H)); if(p==start) break;}
  Collections.reverse(path); return path;
 }
 private boolean inside(int x,int y){return x>=0&&x<W&&y>=0&&y<H;}
}
