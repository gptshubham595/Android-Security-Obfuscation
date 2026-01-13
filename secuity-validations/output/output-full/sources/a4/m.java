package a4;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m extends CancellationException {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f93d = 1;

    public /* synthetic */ m(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f93d) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                break;
            default:
                setStackTrace(d0.k.f1032a);
                break;
        }
        return this;
    }

    public m() {
        super("The coroutine scope left the composition");
    }
}
