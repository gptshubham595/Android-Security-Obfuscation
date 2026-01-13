package androidx.compose.ui.layout;

import j3.g0;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface i extends b1.h {
    static /* synthetic */ b1.q Z(i iVar, int i5, int i6, Map map, u3.l lVar, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i7 & 4) != 0) {
            map = g0.g();
        }
        return iVar.Y(i5, i6, map, lVar);
    }

    static /* synthetic */ b1.q z0(i iVar, int i5, int i6, Map map, u3.l lVar, u3.l lVar2, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i7 & 4) != 0) {
            map = g0.g();
        }
        Map map2 = map;
        if ((i7 & 8) != 0) {
            lVar = null;
        }
        return iVar.f0(i5, i6, map2, lVar, lVar2);
    }

    default b1.q Y(int i5, int i6, Map map, u3.l lVar) {
        return f0(i5, i6, map, null, lVar);
    }

    b1.q f0(int i5, int i6, Map map, u3.l lVar, u3.l lVar2);
}
