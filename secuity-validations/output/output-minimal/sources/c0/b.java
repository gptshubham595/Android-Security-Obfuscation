package c0;

import v3.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private int f1389a;

    public b(int i5) {
        this.f1389a = i5;
    }

    public final int a() {
        return this.f1389a;
    }

    public final void b(int i5) {
        this.f1389a += i5;
    }

    public final void c(int i5) {
        this.f1389a = i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f1389a == ((b) obj).f1389a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f1389a);
    }

    public String toString() {
        return "DeltaCounter(count=" + this.f1389a + ')';
    }

    public /* synthetic */ b(int i5, int i6, h hVar) {
        this((i6 & 1) != 0 ? 0 : i5);
    }
}
