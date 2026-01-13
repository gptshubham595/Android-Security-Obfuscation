package y3;

import b4.u;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import w3.y0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final k f3792a = new k(-1, null, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final int f3793b = b4.a.j(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* renamed from: c, reason: collision with root package name */
    public static final int f3794c = b4.a.j(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* renamed from: d, reason: collision with root package name */
    public static final u f3795d = new u("BUFFERED", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final u f3796e = new u("SHOULD_BUFFER", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final u f3797f = new u("S_RESUMING_BY_RCV", 0);

    /* renamed from: g, reason: collision with root package name */
    public static final u f3798g = new u("RESUMING_BY_EB", 0);

    /* renamed from: h, reason: collision with root package name */
    public static final u f3799h = new u("POISONED", 0);

    /* renamed from: i, reason: collision with root package name */
    public static final u f3800i = new u("DONE_RCV", 0);

    /* renamed from: j, reason: collision with root package name */
    public static final u f3801j = new u("INTERRUPTED_SEND", 0);

    /* renamed from: k, reason: collision with root package name */
    public static final u f3802k = new u("INTERRUPTED_RCV", 0);

    /* renamed from: l, reason: collision with root package name */
    public static final u f3803l = new u("CHANNEL_CLOSED", 0);

    /* renamed from: m, reason: collision with root package name */
    public static final u f3804m = new u("SUSPEND", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final u f3805n = new u("SUSPEND_NO_WAITER", 0);

    /* renamed from: o, reason: collision with root package name */
    public static final u f3806o = new u("FAILED", 0);

    /* renamed from: p, reason: collision with root package name */
    public static final u f3807p = new u("NO_RECEIVE_RESULT", 0);

    /* renamed from: q, reason: collision with root package name */
    public static final u f3808q = new u("CLOSE_HANDLER_CLOSED", 0);

    /* renamed from: r, reason: collision with root package name */
    public static final u f3809r = new u("CLOSE_HANDLER_INVOKED", 0);

    /* renamed from: s, reason: collision with root package name */
    public static final u f3810s = new u("NO_CLOSE_CAUSE", 0);

    public static final boolean a(w3.f fVar, Object obj, o3.f fVar2) {
        w3.g gVar = (w3.g) fVar;
        gVar.getClass();
        u uVar = w3.u.f3715a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w3.g.f3665j;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(gVar);
            if (!(obj2 instanceof y0)) {
                uVar = null;
                break;
            }
            Object objA = w3.g.A((y0) obj2, obj, gVar.f3733f, fVar2);
            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj2, objA)) {
                if (atomicReferenceFieldUpdater.get(gVar) != obj2) {
                    break;
                }
            }
            if (!gVar.v()) {
                gVar.o();
            }
        }
        if (uVar == null) {
            return false;
        }
        gVar.p(gVar.f3733f);
        return true;
    }
}
