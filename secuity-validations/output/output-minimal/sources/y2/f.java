package y2;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final List f6173a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6174b;

    private f(List list, int i5) {
        this.f6173a = list;
        this.f6174b = i5;
        if (list.isEmpty() && i5 == -1) {
            return;
        }
        if (!list.isEmpty()) {
            int size = list.size();
            if (i5 >= 0 && i5 < size) {
                return;
            }
        }
        throw new IllegalArgumentException(("Invalid 'NavigationEventHistory' state:  'currentIndex' must be within the bounds of 'mergedHistory' (or -1 if empty). Received: currentIndex = '" + i5 + "', bounds = '" + j3.q.l(list) + "'.").toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f6174b == fVar.f6174b && v3.n.a(this.f6173a, fVar.f6173a);
    }

    public int hashCode() {
        return (this.f6174b * 31) + this.f6173a.hashCode();
    }

    public String toString() {
        return "NavigationEventHistory(currentIndex=" + this.f6174b + ", mergedHistory=" + this.f6173a + ')';
    }

    public f() {
        this(j3.q.k(), -1);
    }
}
