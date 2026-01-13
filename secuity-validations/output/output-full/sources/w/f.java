package w;

import b1.d1;
import java.lang.reflect.InvocationTargetException;
import v.a1;
import v.f2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final f f3588c = new f(0, 2, 1);

    @Override // w.i0
    public final void a(k0 k0Var, v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        d0.g gVar = (d0.g) k0Var.b(1);
        int i4 = gVar != null ? gVar.f1024a : 0;
        a aVar = (a) k0Var.b(0);
        if (i4 > 0) {
            cVar = new a1(cVar, i4);
        }
        aVar.B(cVar, f2Var, lVar, j0Var != null ? new d1(15, j0Var, f2Var) : null);
    }
}
