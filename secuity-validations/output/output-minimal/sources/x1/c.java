package x1;

import p0.o0;
import p0.x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class c implements o {

    /* renamed from: b, reason: collision with root package name */
    private final long f5996b;

    public /* synthetic */ c(long j5, v3.h hVar) {
        this(j5);
    }

    @Override // x1.o
    public float d() {
        return x0.m(e());
    }

    @Override // x1.o
    public long e() {
        return this.f5996b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && x0.l(this.f5996b, ((c) obj).f5996b);
    }

    @Override // x1.o
    public o0 f() {
        return null;
    }

    public int hashCode() {
        return x0.r(this.f5996b);
    }

    public String toString() {
        return "ColorStyle(value=" + ((Object) x0.s(this.f5996b)) + ')';
    }

    private c(long j5) {
        this.f5996b = j5;
        if (j5 != 16) {
            return;
        }
        s1.a.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }
}
