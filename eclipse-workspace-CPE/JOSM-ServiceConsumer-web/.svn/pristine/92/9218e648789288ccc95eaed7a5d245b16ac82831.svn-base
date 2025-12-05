package hn.com.tigo.josm.service.consumer.utils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.json.JsonObject;

import org.primefaces.context.RequestContext;

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.utils.JsonLoader;
import hn.com.tigo.josm.service.consumer.model.RiskDto;

/**
 * The class RollManager contains the <Usage of this class> for
 * JOSM-ServiceConsumer-web project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 19, 2017
 */
@ManagedBean(name = "rollManager")
@SessionScoped
public class RollManager implements Serializable {

	/**
	 * Attribute that determine a Constant of serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/** The json loader partitions. */
	private JsonLoader jsonLoaderPartitions;

	/** The json loader partitions. */
	private JsonLoader jsonLoaderRisks;

	/** The partitions. */
	private Map<String, String> partitions;

	/** The risks. */
	private Map<String, RiskDto> risks;

	/** The risk dto map. */
	private Map<Integer, RiskDto> levelMap;

	/** The risk dto map. */
	private Map<String, RiskDto> labelMap;

	/** The rolls. */
	private List<String> labelList;

	/** The work space label. */
	private String workSpaceLabel;

	/** The work space. */
	private String workSpace;

	/** The origin partition. */
	private String originPartition;

	/** The destiny partition. */
	private String destinyPartition;

	/** The can export. */
	private boolean canExport;

	/** The flag. */
	private boolean flag;

	/** The user. */
	private String user;

	/** The error label. */
	private String errorLabel;

	/** The error risk label list. */
	private List<String> errorRiskLabelList;

	/** The error roll label. */
	private String errorRollLabel;

	/** The error roll label list. */
	private List<String> errorRollLabelList;

	/** The partition error label. */
	private String partitionErrorLabel;

	/**
	 * Instantiates a new roll manager.
	 */
	public RollManager() {
	}

	/**
	 * Inits the.
	 */
	@PostConstruct
	public void init() {
		partitions = new HashMap<>();
		risks = new HashMap<>();
		jsonLoaderPartitions = FactoryCache.getInstance().getJsonLoaderPartitions();
		jsonLoaderRisks = FactoryCache.getInstance().getJsonLoaderRisks();
		labelList = new ArrayList<>();
		levelMap = new HashMap<>();
		labelMap = new HashMap<>();
		originPartition = null;
		destinyPartition = null;
		canExport = false;
		flag = false;
		user = null;
		errorLabel = null;
		errorRollLabel = null;
		errorRollLabelList = new ArrayList<>();
		errorRiskLabelList = new ArrayList<>();
		partitionErrorLabel = null;
	}

	/**
	 * Gets the partitions.
	 *
	 * @param roll
	 *            the roll
	 * @return the partitions
	 * @throws CacheException
	 *             the cache exception
	 */
	public synchronized String getPartitions(final String roll) throws CacheException {
		if (!this.partitions.containsKey(roll)) {
			final JsonObject config = jsonLoaderPartitions.retrieve().getJsonObject("config");

			final JsonObject jsonConfig = config.getJsonObject(roll);
			if (jsonConfig != null) {
				final String value = jsonConfig.getJsonString("partition").getString();
				this.partitions.put(roll, value);
			} else {
				errorRollLabelList.add(roll);
				return null;
			}

		}
		return this.partitions.get(roll);
	}

	/**
	 * Gets the risks.
	 *
	 * @param partition
	 *            the partition
	 * @return the risks
	 * @throws CacheException
	 *             the cache exception
	 */
	public synchronized void setRisksMap(final String partition) throws CacheException {
		if (!this.risks.containsKey(partition)) {
			final JsonObject config = jsonLoaderRisks.retrieve().getJsonObject("risk");
			final JsonObject jsonConfig = config.getJsonObject(partition);
			if (jsonConfig != null) {
				final Integer level = jsonConfig.getJsonNumber("levelRisk").intValue();
				final String label = jsonConfig.getJsonString("label").getString();
				final RiskDto riskDto = new RiskDto();
				riskDto.setLabel(label);
				riskDto.setLevel(level);
				riskDto.setPartition(partition);
				if (this.levelMap.containsKey(level)) {
					errorRiskLabelList.add(label);
				} else {
					this.levelMap.put(level, riskDto);
					this.risks.put(partition, riskDto);
				}
			} else {
				String key = null;
				for (Entry<String, String> element : this.partitions.entrySet()) {
					if (element.getValue().equals(partition)) {
						partitionErrorLabel = String.format(
								"El JSON de riesgos no contiene configurada la partici\u00f3n ' %s '", partition);
						key = element.getKey();
						break;
					}
				}
				if (key != null) {
					this.partitions.remove(key);
				}
			}
		}
	}

	/**
	 * Order partition list.
	 */
	public void orderPartitionList() {

		this.destinyPartition = null;
		this.labelList = new ArrayList<>();

		if (!errorRollLabelList.isEmpty()) {
			final StringBuilder sb = new StringBuilder();
			sb.append("Archivo de configuraci\u00f3n de roles no contiene :: ");
			for (String element : errorRollLabelList) {
				sb.append(element + "  ");
			}
			errorRollLabel = sb.toString();
		}

		if (!errorRiskLabelList.isEmpty()) {
			final StringBuilder sb = new StringBuilder();
			sb.append("No se ha podido cargar :: ");
			for (String element : errorRiskLabelList) {
				sb.append(element + "  ");
			}
			sb.append("ya que existe un nivel de riesgo con ese n\u00famero.");
			errorLabel = sb.toString();
		}

		final List<Integer> list = new ArrayList<Integer>();
		for (Entry<String, RiskDto> element : this.risks.entrySet()) {
			list.add(element.getValue().getLevel());
		}
		Collections.sort(list);

		int iteration = 0;
		for (Integer i : list) {
			this.labelList.add(this.levelMap.get(i).getLabel());
			this.labelMap.put(this.levelMap.get(i).getLabel(), this.levelMap.get(i));
			if (iteration == 0) {
				this.originPartition = this.levelMap.get(i).getPartition();
				this.workSpaceLabel = this.levelMap.get(i).getLabel();
			} else if (iteration == 1) {
				this.destinyPartition = this.levelMap.get(i).getPartition();
			}
			iteration++;
		}

		if (this.destinyPartition == null) {
			this.destinyPartition = this.originPartition;
			canExport = false;
		} else {
			canExport = true;
		}
		flag = true;
		FactoryCache.getInstance().setNewReset(false);
		final RequestContext requestContext = RequestContext.getCurrentInstance();
		requestContext.execute("window.location.reload();");
	}

	/**
	 * Reload all work space.
	 *
	 * @throws CacheException
	 *             the cache exception
	 */
	public void reLoadAllWorkSpace() throws CacheException {
		this.destinyPartition = null;
		int i = 0;
		for (String label : this.labelList) {
			if (label.equals(this.workSpaceLabel)) {
				this.originPartition = this.labelMap.get(this.workSpaceLabel).getPartition();
				i = this.labelMap.get(this.workSpaceLabel).getLevel();
				break;
			}
		}

		if (this.levelMap.get(i + 1) != null) {
			this.destinyPartition = this.levelMap.get(i + 1).getPartition();
		}

		if (this.destinyPartition == null) {
			this.destinyPartition = this.originPartition;
			canExport = false;
		} else {
			canExport = true;
		}

		final RequestContext requestContext = RequestContext.getCurrentInstance();
		requestContext.execute("window.top.location.reload();");
		requestContext.execute("alert('Has cambiado de ambiente CPE a " + this.workSpaceLabel + "');");
	}

	/**
	 * Validate reset.
	 *
	 * @return true, if successful
	 */
	public boolean validateReset() {
		return FactoryCache.getInstance().isNewReset();
	}

	/**
	 * Gets the origin partition.
	 *
	 * @return the origin partition
	 */
	public String getOriginPartition() {
		return originPartition;
	}

	/**
	 * Gets the destiny partition.
	 *
	 * @return the destiny partition
	 */
	public String getDestinyPartition() {
		return destinyPartition;
	}

	/**
	 * Gets the label list.
	 *
	 * @return the label list
	 */
	public List<String> getLabelList() {
		return labelList;
	}

	/**
	 * Sets the label list.
	 *
	 * @param labelList
	 *            the new label list
	 */
	public void setLabelList(final List<String> labelList) {
		this.labelList = labelList;
	}

	/**
	 * Checks if is can export.
	 *
	 * @return true, if is can export
	 */
	public boolean isCanExport() {
		return canExport;
	}

	/**
	 * Sets the can export.
	 *
	 * @param canExport
	 *            the new can export
	 */
	public void setCanExport(final boolean canExport) {
		this.canExport = canExport;
	}

	/**
	 * Checks if is flag.
	 *
	 * @return true, if is flag
	 */
	public boolean isFlag() {
		return flag;
	}

	/**
	 * Sets the flag.
	 *
	 * @param flag
	 *            the new flag
	 */
	public void setFlag(final boolean flag) {
		this.flag = flag;
	}

	/**
	 * Gets the user.
	 *
	 * @return the user
	 */
	public String getUser() {
		return user;
	}

	/**
	 * Sets the user.
	 *
	 * @param user
	 *            the new user
	 */
	public void setUser(final String user) {
		this.user = user;
	}

	/**
	 * Gets the work space.
	 *
	 * @return the work space
	 */
	public String getWorkSpace() {
		return workSpace;
	}

	/**
	 * Sets the work space.
	 *
	 * @param workSpace
	 *            the new work space
	 */
	public void setWorkSpace(final String workSpace) {
		this.workSpace = workSpace;
		if (workSpace != null) {
			this.workSpaceLabel = workSpace;
		}
	}

	/**
	 * Gets the error label.
	 *
	 * @return the error label
	 */
	public String getErrorLabel() {
		return errorLabel;
	}

	/**
	 * Sets the error label.
	 *
	 * @param errorLabel
	 *            the new error label
	 */
	public void setErrorLabel(final String errorLabel) {
		this.errorLabel = errorLabel;
	}

	/**
	 * Gets the work space label.
	 *
	 * @return the work space label
	 */
	public String getWorkSpaceLabel() {
		return workSpaceLabel;
	}

	/**
	 * Sets the work space label.
	 *
	 * @param workSpaceLabel
	 *            the new work space label
	 */
	public void setWorkSpaceLabel(final String workSpaceLabel) {
		this.workSpaceLabel = workSpaceLabel;
	}

	/**
	 * Gets the error roll label.
	 *
	 * @return the error roll label
	 */
	public String getErrorRollLabel() {
		return errorRollLabel;
	}

	/**
	 * Sets the error roll label.
	 *
	 * @param errorRollLabel
	 *            the new error roll label
	 */
	public void setErrorRollLabel(final String errorRollLabel) {
		this.errorRollLabel = errorRollLabel;
	}

	/**
	 * Gets the partition error label.
	 *
	 * @return the partition error label
	 */
	public String getPartitionErrorLabel() {
		return partitionErrorLabel;
	}

	/**
	 * Sets the partition error label.
	 *
	 * @param partitionErrorLabel
	 *            the new partition error label
	 */
	public void setPartitionErrorLabel(final String partitionErrorLabel) {
		this.partitionErrorLabel = partitionErrorLabel;
	}

}
