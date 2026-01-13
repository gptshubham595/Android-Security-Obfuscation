package z0;

import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public interface b0 extends w1.c {
    default a0 f(int i4, int i5, Map map, o3.c cVar) {
        return g(i4, i5, map, null, cVar);
    }

    a0 g(int i4, int i5, Map map, o3.c cVar, o3.c cVar2);

    w1.i getLayoutDirection();

    boolean o();
}
