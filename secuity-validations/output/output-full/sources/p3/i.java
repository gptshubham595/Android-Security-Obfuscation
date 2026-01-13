package p3;

import i1.t;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends k implements t3.c, o3.c {
    public i(String str, String str2) {
        super(a.f2512d, t.class, str, str2);
    }

    @Override // p3.b
    public final t3.a b() {
        o.f2531a.getClass();
        return this;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        j();
        throw null;
    }

    public final void j() {
        if (this.f2527j) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        t3.a aVarI = i();
        if (aVarI == this) {
            throw new d3.g("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((i) ((t3.c) aVarI)).j();
    }
}
