package androidx.compose.ui.layout;

import h0.m;
import i.v;
import z0.i0;
import z0.k;
import z0.l;
import z0.o0;
import z0.p0;
import z0.q0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final v f149a;

    /* renamed from: b, reason: collision with root package name */
    public static final p0[] f150b;

    /* renamed from: c, reason: collision with root package name */
    public static final v f151c;

    static {
        v vVar = new v(8);
        p0.f3922a.getClass();
        q0 q0Var = o0.f3911g;
        vVar.g(1, q0Var);
        q0 q0Var2 = o0.f3910f;
        vVar.g(2, q0Var2);
        q0 q0Var3 = o0.f3906b;
        vVar.g(4, q0Var3);
        q0 q0Var4 = o0.f3908d;
        vVar.g(8, q0Var4);
        q0 q0Var5 = o0.f3912h;
        vVar.g(16, q0Var5);
        q0 q0Var6 = o0.f3909e;
        vVar.g(32, q0Var6);
        q0 q0Var7 = o0.f3913i;
        vVar.g(64, q0Var7);
        f149a = vVar;
        f150b = new p0[]{q0Var, q0Var2, q0Var3, q0Var7, q0Var5, q0Var6, q0Var4, o0.f3914j, o0.f3907c};
        v vVar2 = new v(7);
        vVar2.g(1, q0Var);
        vVar2.g(2, q0Var2);
        vVar2.g(4, q0Var3);
        vVar2.g(16, q0Var5);
        vVar2.g(64, q0Var7);
        vVar2.g(32, q0Var6);
        vVar2.g(8, q0Var4);
        f151c = vVar2;
    }

    public static final void a(b1.o0 o0Var, k kVar, long j4, int i4, int i5) {
        if (i0.f(j4, -1L)) {
            return;
        }
        o0Var.a(kVar.b(), (int) ((j4 >>> 48) & 65535));
        o0Var.a(kVar.d(), (int) ((j4 >>> 32) & 65535));
        o0Var.a(kVar.c(), i4 - ((int) ((j4 >>> 16) & 65535)));
        o0Var.a(kVar.a(), i5 - ((int) (j4 & 65535)));
    }

    public static final m b(l lVar) {
        return new RulerProviderModifierElement(lVar);
    }
}
