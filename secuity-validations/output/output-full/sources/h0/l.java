package h0;

import b1.j0;
import b1.k1;
import b1.n1;
import w3.n0;
import w3.q;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class l implements b1.j {

    /* renamed from: e, reason: collision with root package name */
    public b4.c f1355e;

    /* renamed from: f, reason: collision with root package name */
    public int f1356f;

    /* renamed from: h, reason: collision with root package name */
    public l f1358h;

    /* renamed from: i, reason: collision with root package name */
    public l f1359i;

    /* renamed from: j, reason: collision with root package name */
    public n1 f1360j;

    /* renamed from: k, reason: collision with root package name */
    public k1 f1361k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1362l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1363m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f1364n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1365o;

    /* renamed from: p, reason: collision with root package name */
    public j0 f1366p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1367q;

    /* renamed from: d, reason: collision with root package name */
    public final l f1354d = this;

    /* renamed from: g, reason: collision with root package name */
    public int f1357g = -1;

    public boolean O() {
        return !(this instanceof l0.m);
    }

    public void P() {
        if (this.f1367q) {
            y0.a.b("node attached multiple times");
        }
        if (this.f1361k == null) {
            y0.a.b("attach invoked on a node without a coordinator");
        }
        this.f1367q = true;
        this.f1364n = true;
    }

    public void Q() {
        if (!this.f1367q) {
            y0.a.b("Cannot detach a node that is not attached");
        }
        if (this.f1364n) {
            y0.a.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.f1365o) {
            y0.a.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.f1367q = false;
        b4.c cVar = this.f1355e;
        if (cVar != null) {
            n nVar = new n("The Modifier.Node was detached");
            n0 n0Var = (n0) cVar.f598d.c(q.f3700e);
            if (n0Var != null) {
                n0Var.a(nVar);
                this.f1355e = null;
            } else {
                throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + cVar).toString());
            }
        }
    }

    public void U() {
        if (!this.f1367q) {
            y0.a.b("reset() called on an unattached node");
        }
        T();
    }

    public void V() {
        if (!this.f1367q) {
            y0.a.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.f1364n) {
            y0.a.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.f1364n = false;
        R();
        this.f1365o = true;
    }

    public void W() {
        if (!this.f1367q) {
            y0.a.b("node detached multiple times");
        }
        if (this.f1361k == null) {
            y0.a.b("detach invoked on a node without a coordinator");
        }
        if (!this.f1365o) {
            y0.a.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.f1365o = false;
        j0 j0Var = this.f1366p;
        if (j0Var != null) {
            j0Var.a();
        }
        S();
    }

    public void X(k1 k1Var) {
        this.f1361k = k1Var;
    }

    public void R() {
    }

    public void S() {
    }

    public void T() {
    }
}
