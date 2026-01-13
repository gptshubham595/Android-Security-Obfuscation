package x0;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    private final long f5956a;

    /* renamed from: b, reason: collision with root package name */
    private final long f5957b;

    /* renamed from: c, reason: collision with root package name */
    private final long f5958c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f5959d;

    /* renamed from: e, reason: collision with root package name */
    private final float f5960e;

    /* renamed from: f, reason: collision with root package name */
    private final long f5961f;

    /* renamed from: g, reason: collision with root package name */
    private final long f5962g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f5963h;

    /* renamed from: i, reason: collision with root package name */
    private final int f5964i;

    /* renamed from: j, reason: collision with root package name */
    private final long f5965j;

    /* renamed from: k, reason: collision with root package name */
    private List f5966k;

    /* renamed from: l, reason: collision with root package name */
    private long f5967l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f5968m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f5969n;

    /* renamed from: o, reason: collision with root package name */
    private w f5970o;

    public /* synthetic */ w(long j5, long j6, long j7, boolean z4, float f5, long j8, long j9, boolean z5, boolean z6, int i5, long j10, v3.h hVar) {
        this(j5, j6, j7, z4, f5, j8, j9, z5, z6, i5, j10);
    }

    public static /* synthetic */ w b(w wVar, long j5, long j6, long j7, boolean z4, long j8, long j9, boolean z5, int i5, List list, long j10, int i6, Object obj) {
        long j11;
        long j12 = (i6 & 1) != 0 ? wVar.f5956a : j5;
        long j13 = (i6 & 2) != 0 ? wVar.f5957b : j6;
        long j14 = (i6 & 4) != 0 ? wVar.f5958c : j7;
        boolean z6 = (i6 & 8) != 0 ? wVar.f5959d : z4;
        long j15 = (i6 & 16) != 0 ? wVar.f5961f : j8;
        long j16 = (i6 & 32) != 0 ? wVar.f5962g : j9;
        boolean z7 = (i6 & 64) != 0 ? wVar.f5963h : z5;
        int i7 = (i6 & 128) != 0 ? wVar.f5964i : i5;
        if ((i6 & 512) != 0) {
            j11 = wVar.f5965j;
            j12 = j12;
        } else {
            j11 = j10;
        }
        return wVar.a(j12, j13, j14, z6, j15, j16, z7, i7, list, j11);
    }

    public final w a(long j5, long j6, long j7, boolean z4, long j8, long j9, boolean z5, int i5, List list, long j10) {
        w wVarC = c(j5, j6, j7, z4, this.f5960e, j8, j9, z5, i5, list, j10);
        w wVar = this.f5970o;
        if (wVar == null) {
            wVar = this;
        }
        wVarC.f5970o = wVar;
        return wVarC;
    }

    public final w c(long j5, long j6, long j7, boolean z4, float f5, long j8, long j9, boolean z5, int i5, List list, long j10) {
        w wVar = new w(j5, j6, j7, z4, f5, j8, j9, z5, false, i5, list, j10, this.f5967l, null);
        w wVar2 = this.f5970o;
        if (wVar2 == null) {
            wVar2 = this;
        }
        wVar.f5970o = wVar2;
        return wVar;
    }

    public final List d() {
        List list = this.f5966k;
        return list == null ? j3.q.k() : list;
    }

    public final long e() {
        return this.f5956a;
    }

    public final long f() {
        return this.f5958c;
    }

    public final boolean g() {
        return this.f5959d;
    }

    public final float h() {
        return this.f5960e;
    }

    public final long i() {
        return this.f5962g;
    }

    public final boolean j() {
        return this.f5963h;
    }

    public final int k() {
        return this.f5964i;
    }

    public final long l() {
        return this.f5957b;
    }

    public final boolean m() {
        w wVar = this.f5970o;
        return wVar != null ? wVar.m() : this.f5968m || this.f5969n;
    }

    public String toString() {
        return "PointerInputChange(id=" + ((Object) v.d(this.f5956a)) + ", uptimeMillis=" + this.f5957b + ", position=" + ((Object) o0.f.n(this.f5958c)) + ", pressed=" + this.f5959d + ", pressure=" + this.f5960e + ", previousUptimeMillis=" + this.f5961f + ", previousPosition=" + ((Object) o0.f.n(this.f5962g)) + ", previousPressed=" + this.f5963h + ", isConsumed=" + m() + ", type=" + ((Object) f0.i(this.f5964i)) + ", historical=" + d() + ",scrollDelta=" + ((Object) o0.f.n(this.f5965j)) + ')';
    }

    public /* synthetic */ w(long j5, long j6, long j7, boolean z4, float f5, long j8, long j9, boolean z5, boolean z6, int i5, List list, long j10, long j11, v3.h hVar) {
        this(j5, j6, j7, z4, f5, j8, j9, z5, z6, i5, list, j10, j11);
    }

    private w(long j5, long j6, long j7, boolean z4, float f5, long j8, long j9, boolean z5, boolean z6, int i5, long j10) {
        this.f5956a = j5;
        this.f5957b = j6;
        this.f5958c = j7;
        this.f5959d = z4;
        this.f5960e = f5;
        this.f5961f = j8;
        this.f5962g = j9;
        this.f5963h = z5;
        this.f5964i = i5;
        this.f5965j = j10;
        this.f5967l = o0.f.f3816b.c();
        this.f5968m = z6;
        this.f5969n = z6;
    }

    public /* synthetic */ w(long j5, long j6, long j7, boolean z4, float f5, long j8, long j9, boolean z5, boolean z6, int i5, long j10, int i6, v3.h hVar) {
        this(j5, j6, j7, z4, f5, j8, j9, z5, z6, (i6 & 512) != 0 ? f0.f5905a.d() : i5, (i6 & 1024) != 0 ? o0.f.f3816b.c() : j10, null);
    }

    private w(long j5, long j6, long j7, boolean z4, float f5, long j8, long j9, boolean z5, boolean z6, int i5, List list, long j10, long j11) {
        this(j5, j6, j7, z4, f5, j8, j9, z5, z6, i5, j10, null);
        this.f5966k = list;
        this.f5967l = j11;
    }
}
