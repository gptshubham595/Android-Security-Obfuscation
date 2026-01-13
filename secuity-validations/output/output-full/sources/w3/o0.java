package w3;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o0 extends CancellationException {

    /* renamed from: d, reason: collision with root package name */
    public final transient u0 f3696d;

    public o0(String str, Throwable th, u0 u0Var) {
        super(str);
        this.f3696d = u0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return p3.g.a(o0Var.getMessage(), getMessage()) && p3.g.a(o0Var.f3696d, this.f3696d) && p3.g.a(o0Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        p3.g.b(message);
        int iHashCode = (this.f3696d.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f3696d;
    }
}
