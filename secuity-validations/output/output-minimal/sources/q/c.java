package q;

import p0.x0;
import v3.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final long f4143a;

    /* renamed from: b, reason: collision with root package name */
    private final long f4144b;

    public /* synthetic */ c(long j5, long j6, h hVar) {
        this(j5, j6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return x0.l(this.f4143a, cVar.f4143a) && x0.l(this.f4144b, cVar.f4144b);
    }

    public int hashCode() {
        return (x0.r(this.f4143a) * 31) + x0.r(this.f4144b);
    }

    public String toString() {
        return "SelectionColors(selectionHandleColor=" + ((Object) x0.s(this.f4143a)) + ", selectionBackgroundColor=" + ((Object) x0.s(this.f4144b)) + ')';
    }

    private c(long j5, long j6) {
        this.f4143a = j5;
        this.f4144b = j6;
    }
}
