package w;

import java.util.List;
import v.f2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final g f3590c = new g(0, 2, 1);

    @Override // w.i0
    public final void a(k0 k0Var, v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var) {
        int i4 = ((d0.g) k0Var.b(0)).f1024a;
        List list = (List) k0Var.b(1);
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = list.get(i5);
            int i6 = i4 + i5;
            cVar.b(i6, obj);
            cVar.f(i6, obj);
        }
    }
}
