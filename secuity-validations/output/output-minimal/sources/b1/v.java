package b1;

import v.c4;
import v.n4;
import v.p2;
import v.s1;
import v.u1;
import v.v1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: f, reason: collision with root package name */
    private final androidx.compose.ui.layout.n f1340f;

    /* renamed from: g, reason: collision with root package name */
    private final androidx.compose.ui.layout.n f1341g;

    /* renamed from: a, reason: collision with root package name */
    private final v1 f1335a = n4.c(Boolean.TRUE, null, 2, null);

    /* renamed from: b, reason: collision with root package name */
    private final v1 f1336b = n4.c(Boolean.FALSE, null, 2, null);

    /* renamed from: c, reason: collision with root package name */
    private final s1 f1337c = p2.a(0.0f);

    /* renamed from: d, reason: collision with root package name */
    private final u1 f1338d = c4.a(0);

    /* renamed from: e, reason: collision with root package name */
    private final s1 f1339e = p2.a(1.0f);

    /* renamed from: h, reason: collision with root package name */
    private long f1342h = u.a();

    /* renamed from: i, reason: collision with root package name */
    private long f1343i = u.a();

    /* renamed from: j, reason: collision with root package name */
    private long f1344j = u.a();

    /* renamed from: k, reason: collision with root package name */
    private long f1345k = u.a();

    public v(String str) {
        this.f1340f = androidx.compose.ui.layout.p.a(str + " source");
        this.f1341g = androidx.compose.ui.layout.p.a(str + " target");
    }

    public final long a() {
        return this.f1342h;
    }

    public final long b() {
        return this.f1343i;
    }

    public androidx.compose.ui.layout.n c() {
        return this.f1340f;
    }

    public final long d() {
        return this.f1344j;
    }

    public androidx.compose.ui.layout.n e() {
        return this.f1341g;
    }

    public final long f() {
        return this.f1345k;
    }

    public boolean g() {
        return ((Boolean) this.f1336b.getValue()).booleanValue();
    }

    public void h(float f5) {
        this.f1339e.f(f5);
    }

    public void i(boolean z4) {
        this.f1336b.setValue(Boolean.valueOf(z4));
    }

    public final void j(long j5) {
        this.f1342h = j5;
    }

    public void k(long j5) {
        this.f1338d.h(j5);
    }

    public void l(float f5) {
        this.f1337c.f(f5);
    }

    public final void m(long j5) {
        this.f1343i = j5;
    }

    public final void n(long j5) {
        this.f1344j = j5;
    }

    public final void o(long j5) {
        this.f1345k = j5;
    }

    public void p(boolean z4) {
        this.f1335a.setValue(Boolean.valueOf(z4));
    }
}
