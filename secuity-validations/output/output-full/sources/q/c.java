package q;

import n0.l;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f2536a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2537b;

    public c(long j4, long j5) {
        this.f2536a = j4;
        this.f2537b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.c(this.f2536a, cVar.f2536a) && l.c(this.f2537b, cVar.f2537b);
    }

    public final int hashCode() {
        int i4 = l.f2271g;
        return Long.hashCode(this.f2537b) + (Long.hashCode(this.f2536a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        b1.c.g(this.f2536a, sb, ", selectionBackgroundColor=");
        sb.append((Object) l.i(this.f2537b));
        sb.append(')');
        return sb.toString();
    }
}
