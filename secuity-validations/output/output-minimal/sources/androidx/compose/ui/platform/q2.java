package androidx.compose.ui.platform;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q2 implements d1.l1 {

    /* renamed from: m, reason: collision with root package name */
    private final int f826m;

    /* renamed from: n, reason: collision with root package name */
    private final List f827n;

    /* renamed from: o, reason: collision with root package name */
    private Float f828o;

    /* renamed from: p, reason: collision with root package name */
    private Float f829p;

    public q2(int i5, List list, Float f5, Float f6, k1.h hVar, k1.h hVar2) {
        this.f826m = i5;
        this.f827n = list;
        this.f828o = f5;
        this.f829p = f6;
    }

    @Override // d1.l1
    public boolean T() {
        return this.f827n.contains(this);
    }

    public final k1.h a() {
        return null;
    }

    public final Float b() {
        return this.f828o;
    }

    public final Float c() {
        return this.f829p;
    }

    public final int d() {
        return this.f826m;
    }

    public final k1.h e() {
        return null;
    }

    public final void f(k1.h hVar) {
    }

    public final void g(k1.h hVar) {
    }
}
