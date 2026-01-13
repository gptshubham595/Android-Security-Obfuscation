package c4;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l1 extends CancellationException {

    /* renamed from: m, reason: collision with root package name */
    public final transient k1 f1456m;

    public l1(String str, Throwable th, k1 k1Var) {
        super(str);
        this.f1456m = k1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return v3.n.a(l1Var.getMessage(), getMessage()) && v3.n.a(l1Var.f1456m, this.f1456m) && v3.n.a(l1Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        v3.n.b(message);
        int iHashCode = ((message.hashCode() * 31) + this.f1456m.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f1456m;
    }
}
