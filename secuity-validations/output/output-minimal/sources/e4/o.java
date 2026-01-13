package e4;

import c4.b1;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class o {
    public static final void a(v vVar, Throwable th) {
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = b1.a("Channel was consumed, consumer had failed", th);
            }
        }
        vVar.c(cancellationExceptionA);
    }
}
