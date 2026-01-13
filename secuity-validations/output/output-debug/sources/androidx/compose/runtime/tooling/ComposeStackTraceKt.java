package androidx.compose.runtime.tooling;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComposeStackTrace.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0000\u001a \u0010\u0007\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0000\u001a\u001e\u0010\b\u001a\u00020\t*\u00060\nj\u0002`\u000b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"tryAttachComposeStackTrace", "", "", "trace", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/tooling/ComposeStackTraceFrame;", "attachComposeStackTrace", "appendStackTrace", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "RuntimePackageHash", "", "IncludeDebugInfo", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposeStackTraceKt {
    private static final boolean IncludeDebugInfo = false;
    private static final String RuntimePackageHash = "9igjgp";

    public static final boolean tryAttachComposeStackTrace(Throwable $this$tryAttachComposeStackTrace, Function0<? extends List<ComposeStackTraceFrame>> function0) {
        boolean z;
        Throwable traceException;
        boolean result = false;
        Iterable $this$none$iv = ExceptionsKt.getSuppressedExceptions($this$tryAttachComposeStackTrace);
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    Throwable it2 = (Throwable) element$iv;
                    if (it2 instanceof DiagnosticComposeException) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            try {
                List frames = function0.invoke();
                result = !frames.isEmpty();
                traceException = result ? new DiagnosticComposeException(frames) : null;
            } catch (Throwable th) {
                traceException = th;
            }
            if (traceException != null) {
                ExceptionsKt.addSuppressed($this$tryAttachComposeStackTrace, traceException);
            }
        }
        return result;
    }

    public static final Throwable attachComposeStackTrace(Throwable $this$attachComposeStackTrace, Function0<? extends List<ComposeStackTraceFrame>> function0) {
        tryAttachComposeStackTrace($this$attachComposeStackTrace, function0);
        return $this$attachComposeStackTrace;
    }

    public static final void appendStackTrace(StringBuilder $this$appendStackTrace, List<ComposeStackTraceFrame> list) {
        String str = null;
        String str2 = null;
        List $this$appendStackTrace_u24lambda_u245 = CollectionsKt.createListBuilder();
        List $this$fastForEach$iv = CollectionsKt.asReversed(list);
        int index$iv = 0;
        int size = $this$fastForEach$iv.size();
        while (index$iv < size) {
            Object item$iv = $this$fastForEach$iv.get(index$iv);
            ComposeStackTraceFrame frame = (ComposeStackTraceFrame) item$iv;
            SourceInformation sourceInfo = frame.getSourceInfo();
            String functionName = sourceInfo.getFunctionName();
            if (functionName == null) {
                functionName = sourceInfo.getIsCall() ? "<lambda>" : null;
                if (functionName == null) {
                    functionName = str == null ? "<unknown function>" : str;
                }
            }
            String fileName = sourceInfo.getSourceFile();
            if (fileName == null) {
                fileName = str2 == null ? "<unknown file>" : str2;
            }
            List lineNumbers = sourceInfo.getLocations();
            String resolvedLine = (frame.getGroupOffset() == null || frame.getGroupOffset().intValue() >= lineNumbers.size()) ? "<unknown line>" : String.valueOf(lineNumbers.get(frame.getGroupOffset().intValue()).getLineNumber());
            StringBuilder $this$appendStackTrace_u24lambda_u245_u24lambda_u244_u24lambda_u243 = new StringBuilder();
            $this$appendStackTrace_u24lambda_u245_u24lambda_u244_u24lambda_u243.append(functionName);
            List list2 = $this$appendStackTrace_u24lambda_u245;
            $this$appendStackTrace_u24lambda_u245_u24lambda_u244_u24lambda_u243.append('(');
            $this$appendStackTrace_u24lambda_u245_u24lambda_u244_u24lambda_u243.append(fileName);
            $this$appendStackTrace_u24lambda_u245_u24lambda_u244_u24lambda_u243.append(':');
            $this$appendStackTrace_u24lambda_u245_u24lambda_u244_u24lambda_u243.append(resolvedLine);
            $this$appendStackTrace_u24lambda_u245_u24lambda_u244_u24lambda_u243.append(')');
            String traceLine = $this$appendStackTrace_u24lambda_u245_u24lambda_u244_u24lambda_u243.toString();
            Intrinsics.checkNotNullExpressionValue(traceLine, "toString(...)");
            if (!sourceInfo.getIsCall()) {
            }
            if (!Intrinsics.areEqual(sourceInfo.getFunctionName(), "rememberCompositionContext") || !Intrinsics.areEqual(sourceInfo.getPackageHash(), RuntimePackageHash)) {
                $this$appendStackTrace_u24lambda_u245.add(traceLine);
            }
            str = functionName;
            index$iv++;
            str2 = fileName;
            $this$appendStackTrace_u24lambda_u245 = list2;
        }
        List lines = CollectionsKt.build($this$appendStackTrace_u24lambda_u245);
        List $this$fastForEach$iv2 = CollectionsKt.asReversed(lines);
        int size2 = $this$fastForEach$iv2.size();
        for (int index$iv2 = 0; index$iv2 < size2; index$iv2++) {
            Object item$iv2 = $this$fastForEach$iv2.get(index$iv2);
            String it = (String) item$iv2;
            StringBuilder sbAppend = $this$appendStackTrace.append("\tat " + it);
            Intrinsics.checkNotNullExpressionValue(sbAppend, "append(...)");
            Intrinsics.checkNotNullExpressionValue(sbAppend.append('\n'), "append(...)");
        }
    }
}
