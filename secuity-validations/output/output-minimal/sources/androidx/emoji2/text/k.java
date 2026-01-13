package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.emoji2.text.f;
import h2.f;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class k extends f.c {

    /* renamed from: k, reason: collision with root package name */
    private static final a f1050k = new a();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class a {
        public Typeface a(Context context, f.b bVar) {
            return h2.f.a(context, null, new f.b[]{bVar});
        }

        public f.a b(Context context, h2.c cVar) {
            return h2.f.b(context, null, cVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class b implements f.h {

        /* renamed from: a, reason: collision with root package name */
        private final Context f1051a;

        /* renamed from: b, reason: collision with root package name */
        private final h2.c f1052b;

        /* renamed from: c, reason: collision with root package name */
        private final a f1053c;

        /* renamed from: d, reason: collision with root package name */
        private final Object f1054d = new Object();

        /* renamed from: e, reason: collision with root package name */
        private Handler f1055e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f1056f;

        /* renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f1057g;

        /* renamed from: h, reason: collision with root package name */
        f.i f1058h;

        /* renamed from: i, reason: collision with root package name */
        private ContentObserver f1059i;

        /* renamed from: j, reason: collision with root package name */
        private Runnable f1060j;

        b(Context context, h2.c cVar, a aVar) {
            j2.c.d(context, "Context cannot be null");
            j2.c.d(cVar, "FontRequest cannot be null");
            this.f1051a = context.getApplicationContext();
            this.f1052b = cVar;
            this.f1053c = aVar;
        }

        private void b() {
            synchronized (this.f1054d) {
                try {
                    this.f1058h = null;
                    ContentObserver contentObserver = this.f1059i;
                    if (contentObserver != null) {
                        this.f1053c.c(this.f1051a, contentObserver);
                        this.f1059i = null;
                    }
                    Handler handler = this.f1055e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f1060j);
                    }
                    this.f1055e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f1057g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f1056f = null;
                    this.f1057g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private f.b e() {
            try {
                f.a aVarB = this.f1053c.b(this.f1051a, this.f1052b);
                if (aVarB.d() == 0) {
                    f.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.d() + ")");
            } catch (PackageManager.NameNotFoundException e5) {
                throw new RuntimeException("provider not found", e5);
            }
        }

        @Override // androidx.emoji2.text.f.h
        public void a(f.i iVar) {
            j2.c.d(iVar, "LoaderCallback cannot be null");
            synchronized (this.f1054d) {
                this.f1058h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f1054d) {
                try {
                    if (this.f1058h == null) {
                        return;
                    }
                    try {
                        f.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f1054d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            g2.d.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f1053c.a(this.f1051a, bVarE);
                            ByteBuffer byteBufferD = e2.r.d(this.f1051a, null, bVarE.e());
                            if (byteBufferD == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n nVarB = n.b(typefaceA, byteBufferD);
                            g2.d.b();
                            synchronized (this.f1054d) {
                                try {
                                    f.i iVar = this.f1058h;
                                    if (iVar != null) {
                                        iVar.b(nVarB);
                                    }
                                } finally {
                                }
                            }
                            b();
                        } catch (Throwable th) {
                            g2.d.b();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (this.f1054d) {
                            try {
                                f.i iVar2 = this.f1058h;
                                if (iVar2 != null) {
                                    iVar2.a(th2);
                                }
                                b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        void d() {
            synchronized (this.f1054d) {
                try {
                    if (this.f1058h == null) {
                        return;
                    }
                    if (this.f1056f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = c.b("emojiCompat");
                        this.f1057g = threadPoolExecutorB;
                        this.f1056f = threadPoolExecutorB;
                    }
                    this.f1056f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f1061m.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f1054d) {
                this.f1056f = executor;
            }
        }
    }

    public k(Context context, h2.c cVar) {
        super(new b(context, cVar, f1050k));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
