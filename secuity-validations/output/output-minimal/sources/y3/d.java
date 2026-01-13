package y3;

import j3.f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class d implements Iterable, w3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final a f6204p = new a(null);

    /* renamed from: m, reason: collision with root package name */
    private final int f6205m;

    /* renamed from: n, reason: collision with root package name */
    private final int f6206n;

    /* renamed from: o, reason: collision with root package name */
    private final int f6207o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final d a(int i5, int i6, int i7) {
            return new d(i5, i6, i7);
        }

        private a() {
        }
    }

    public d(int i5, int i6, int i7) {
        if (i7 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i7 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f6205m = i5;
        this.f6206n = q3.c.b(i5, i6, i7);
        this.f6207o = i7;
    }

    public final int d() {
        return this.f6205m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f6205m == dVar.f6205m && this.f6206n == dVar.f6206n && this.f6207o == dVar.f6207o;
    }

    public final int h() {
        return this.f6206n;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f6205m * 31) + this.f6206n) * 31) + this.f6207o;
    }

    public final int i() {
        return this.f6207o;
    }

    public boolean isEmpty() {
        return this.f6207o > 0 ? this.f6205m > this.f6206n : this.f6205m < this.f6206n;
    }

    @Override // java.lang.Iterable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public f0 iterator() {
        return new e(this.f6205m, this.f6206n, this.f6207o);
    }

    public String toString() {
        StringBuilder sb;
        int i5;
        if (this.f6207o > 0) {
            sb = new StringBuilder();
            sb.append(this.f6205m);
            sb.append("..");
            sb.append(this.f6206n);
            sb.append(" step ");
            i5 = this.f6207o;
        } else {
            sb = new StringBuilder();
            sb.append(this.f6205m);
            sb.append(" downTo ");
            sb.append(this.f6206n);
            sb.append(" step ");
            i5 = -this.f6207o;
        }
        sb.append(i5);
        return sb.toString();
    }
}
