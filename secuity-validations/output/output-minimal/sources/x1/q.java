package x1;

import y1.u;
import y1.v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final a f6079c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final q f6080d = new q(0, 0, 3, null);

    /* renamed from: a, reason: collision with root package name */
    private final long f6081a;

    /* renamed from: b, reason: collision with root package name */
    private final long f6082b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final q a() {
            return q.f6080d;
        }

        private a() {
        }
    }

    public /* synthetic */ q(long j5, long j6, v3.h hVar) {
        this(j5, j6);
    }

    public final long b() {
        return this.f6081a;
    }

    public final long c() {
        return this.f6082b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return u.e(this.f6081a, qVar.f6081a) && u.e(this.f6082b, qVar.f6082b);
    }

    public int hashCode() {
        return (u.i(this.f6081a) * 31) + u.i(this.f6082b);
    }

    public String toString() {
        return "TextIndent(firstLine=" + ((Object) u.j(this.f6081a)) + ", restLine=" + ((Object) u.j(this.f6082b)) + ')';
    }

    private q(long j5, long j6) {
        this.f6081a = j5;
        this.f6082b = j6;
    }

    public /* synthetic */ q(long j5, long j6, int i5, v3.h hVar) {
        this((i5 & 1) != 0 ? v.e(0) : j5, (i5 & 2) != 0 ? v.e(0) : j6, null);
    }
}
