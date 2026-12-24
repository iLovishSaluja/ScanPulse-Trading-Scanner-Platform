import { Trash2 } from "lucide-react";
import Select from "./ui/Select";
import Input from "./ui/Input";
import {
  INDICATORS,
  OPERATORS,
  TIMEFRAMES,
  FLAT_INDICATORS,
  needsPeriod,
  isSupertrend,
} from "../constants/scannerOptions";

// One row = one ConditionDto from the backend.
// leftIndicator/leftPeriod, operator, rightType (VALUE | INDICATOR),
// rightValue OR rightIndicator/rightPeriod, plus atrPeriod/multiplier for Supertrend.
export default function ConditionRow({ condition, onChange, onRemove, canRemove }) {
  const update = (patch) => onChange({ ...condition, ...patch });

  const leftLabel =
    FLAT_INDICATORS.find((i) => i.value === condition.leftIndicator)?.label || "";

  return (
    <div className="grid grid-cols-1 gap-3 rounded-xl border border-line bg-panel2/60 p-4 md:grid-cols-12 md:items-end">
      <div className="md:col-span-2">
        <Select
          label="Timeframe"
          value={condition.timeframe}
          onChange={(e) => update({ timeframe: e.target.value })}
        >
          {TIMEFRAMES.map((tf) => (
            <option key={tf.value} value={tf.value}>
              {tf.label}
            </option>
          ))}
        </Select>
      </div>

      <div className="md:col-span-2">
        <Select
          label="Left"
          value={condition.leftIndicator}
          onChange={(e) => update({ leftIndicator: e.target.value })}
        >
          {INDICATORS.map((group) => (
            <optgroup key={group.group} label={group.group}>
              {group.options.map((opt) => (
                <option key={opt.value} value={opt.value}>
                  {opt.label}
                </option>
              ))}
            </optgroup>
          ))}
        </Select>
      </div>

      {needsPeriod(condition.leftIndicator) && (
        <div className="md:col-span-1">
          <Input
            label="Period"
            type="number"
            min={1}
            value={condition.leftPeriod ?? ""}
            onChange={(e) => update({ leftPeriod: Number(e.target.value) })}
          />
        </div>
      )}

      {isSupertrend(condition.leftIndicator) && (
        <>
          <div className="md:col-span-1">
            <Input
              label="ATR Period"
              type="number"
              min={1}
              value={condition.atrPeriod ?? ""}
              onChange={(e) => update({ atrPeriod: Number(e.target.value) })}
            />
          </div>
          <div className="md:col-span-1">
            <Input
              label="Multiplier"
              type="number"
              step="0.1"
              value={condition.multiplier ?? ""}
              onChange={(e) => update({ multiplier: Number(e.target.value) })}
            />
          </div>
        </>
      )}

      <div className="md:col-span-2">
        <Select
          label="Operator"
          value={condition.operator}
          onChange={(e) => update({ operator: e.target.value })}
        >
          {OPERATORS.map((op) => (
            <option key={op.value} value={op.value}>
              {op.label}
            </option>
          ))}
        </Select>
      </div>

      <div className="md:col-span-2">
        <Select
          label="Compare to"
          value={condition.rightType}
          onChange={(e) =>
            update({
              rightType: e.target.value,
              rightIndicator: e.target.value === "VALUE" ? "" : condition.rightIndicator,
              rightValue: e.target.value === "INDICATOR" ? null : condition.rightValue,
            })
          }
        >
          <option value="VALUE">Fixed value</option>
          <option value="INDICATOR">{leftLabel || "Another"} indicator</option>
        </Select>
      </div>

      {condition.rightType === "VALUE" ? (
        <div className="md:col-span-2">
          <Input
            label="Value"
            type="number"
            step="0.01"
            value={condition.rightValue ?? ""}
            onChange={(e) => update({ rightValue: Number(e.target.value) })}
          />
        </div>
      ) : (
        <>
          <div className="md:col-span-2">
            <Select
              label="Right indicator"
              value={condition.rightIndicator || ""}
              onChange={(e) => update({ rightIndicator: e.target.value })}
            >
              <option value="" disabled>
                Select…
              </option>
              {INDICATORS.map((group) => (
                <optgroup key={group.group} label={group.group}>
                  {group.options.map((opt) => (
                    <option key={opt.value} value={opt.value}>
                      {opt.label}
                    </option>
                  ))}
                </optgroup>
              ))}
            </Select>
          </div>
          {needsPeriod(condition.rightIndicator) && (
            <div className="md:col-span-1">
              <Input
                label="Period"
                type="number"
                min={1}
                value={condition.rightPeriod ?? ""}
                onChange={(e) => update({ rightPeriod: Number(e.target.value) })}
              />
            </div>
          )}
        </>
      )}

      <div className="flex md:col-span-1 md:justify-end">
        <button
          type="button"
          onClick={onRemove}
          disabled={!canRemove}
          className="rounded-lg p-2.5 text-mute transition-colors hover:bg-down/10 hover:text-down disabled:cursor-not-allowed disabled:opacity-30"
          title="Remove condition"
        >
          <Trash2 className="h-4 w-4" />
        </button>
      </div>
    </div>
  );
}
